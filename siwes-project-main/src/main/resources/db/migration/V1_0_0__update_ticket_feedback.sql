-- ============================================================
-- MABLEWAVE SUPPORTDESK
-- Complete initial PostgreSQL schema
-- ============================================================

-- ============================================================
-- 1. USERS
-- ============================================================

CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,

                       full_name VARCHAR(150) NOT NULL,
                       email VARCHAR(150) NOT NULL,
                       password VARCHAR(255) NOT NULL,
                       phone_number VARCHAR(30),

                       status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',

                       last_login_at TIMESTAMP,
                       password_changed_at TIMESTAMP,

                       created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP,

                       CONSTRAINT uk_users_email UNIQUE (email),

                       CONSTRAINT chk_users_status
                           CHECK (
                               status IN (
                                          'ACTIVE',
                                          'INACTIVE',
                                          'LOCKED',
                                          'SUSPENDED'
                                   )
                               )
);

CREATE INDEX idx_users_email
    ON users(email);

CREATE INDEX idx_users_status
    ON users(status);


-- ============================================================
-- 2. ROLES
-- ============================================================

CREATE TABLE roles (
                       id BIGSERIAL PRIMARY KEY,

                       name VARCHAR(100) NOT NULL,
                       description VARCHAR(500),
                       active BOOLEAN NOT NULL DEFAULT TRUE,

                       created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP,

                       CONSTRAINT uk_roles_name UNIQUE (name)
);


-- ============================================================
-- 3. PERMISSIONS
-- ============================================================

CREATE TABLE permissions (
                             id BIGSERIAL PRIMARY KEY,

                             name VARCHAR(120) NOT NULL,
                             description VARCHAR(500),

                             created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                             updated_at TIMESTAMP,

                             CONSTRAINT uk_permissions_name UNIQUE (name)
);


-- ============================================================
-- 4. USER ROLES
-- ============================================================

CREATE TABLE user_roles (
                            id BIGSERIAL PRIMARY KEY,

                            user_id BIGINT NOT NULL,
                            role_id BIGINT NOT NULL,

                            created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                            updated_at TIMESTAMP,

                            CONSTRAINT fk_user_roles_user
                                FOREIGN KEY (user_id)
                                    REFERENCES users(id)
                                    ON DELETE CASCADE,

                            CONSTRAINT fk_user_roles_role
                                FOREIGN KEY (role_id)
                                    REFERENCES roles(id)
                                    ON DELETE CASCADE,

                            CONSTRAINT uk_user_roles_user_role
                                UNIQUE (user_id, role_id)
);

CREATE INDEX idx_user_roles_user
    ON user_roles(user_id);

CREATE INDEX idx_user_roles_role
    ON user_roles(role_id);


-- ============================================================
-- 5. ROLE PERMISSIONS
-- ============================================================

CREATE TABLE role_permissions (
                                  id BIGSERIAL PRIMARY KEY,

                                  role_id BIGINT NOT NULL,
                                  permission_id BIGINT NOT NULL,

                                  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                  updated_at TIMESTAMP,

                                  CONSTRAINT fk_role_permissions_role
                                      FOREIGN KEY (role_id)
                                          REFERENCES roles(id)
                                          ON DELETE CASCADE,

                                  CONSTRAINT fk_role_permissions_permission
                                      FOREIGN KEY (permission_id)
                                          REFERENCES permissions(id)
                                          ON DELETE CASCADE,

                                  CONSTRAINT uk_role_permissions_role_permission
                                      UNIQUE (role_id, permission_id)
);

CREATE INDEX idx_role_permissions_role
    ON role_permissions(role_id);

CREATE INDEX idx_role_permissions_permission
    ON role_permissions(permission_id);


-- ============================================================
-- 6. CLIENTS
-- ============================================================

CREATE TABLE clients (
                         id BIGSERIAL PRIMARY KEY,

                         company_name VARCHAR(180) NOT NULL,
                         contact_person VARCHAR(150),
                         email VARCHAR(150) NOT NULL,
                         phone_number VARCHAR(30),
                         address VARCHAR(500),

                         status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',

                         created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                         updated_at TIMESTAMP,

                         CONSTRAINT uk_clients_email UNIQUE (email),

                         CONSTRAINT chk_clients_status
                             CHECK (
                                 status IN (
                                            'ACTIVE',
                                            'INACTIVE',
                                            'SUSPENDED'
                                     )
                                 )
);

CREATE INDEX idx_clients_company_name
    ON clients(company_name);

CREATE INDEX idx_clients_email
    ON clients(email);

CREATE INDEX idx_clients_status
    ON clients(status);


-- ============================================================
-- 7. CLIENT SYSTEMS
-- ============================================================

CREATE TABLE client_systems (
                                id BIGSERIAL PRIMARY KEY,

                                system_name VARCHAR(180) NOT NULL,
                                description VARCHAR(1000),
                                environment VARCHAR(50),
                                application_url VARCHAR(500),

                                status VARCHAR(40) NOT NULL DEFAULT 'ACTIVE',

                                client_id BIGINT NOT NULL,

                                created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                updated_at TIMESTAMP,

                                CONSTRAINT fk_client_systems_client
                                    FOREIGN KEY (client_id)
                                        REFERENCES clients(id)
                                        ON DELETE RESTRICT,

                                CONSTRAINT uk_client_systems_client_name
                                    UNIQUE (client_id, system_name),

                                CONSTRAINT chk_client_systems_status
                                    CHECK (
                                        status IN (
                                                   'ACTIVE',
                                                   'INACTIVE',
                                                   'UNDER_MAINTENANCE',
                                                   'DECOMMISSIONED'
                                            )
                                        )
);

CREATE INDEX idx_client_systems_client
    ON client_systems(client_id);

CREATE INDEX idx_client_systems_status
    ON client_systems(status);


-- ============================================================
-- 8. STAFF
-- ============================================================

CREATE TABLE staff (
                       id BIGSERIAL PRIMARY KEY,

                       employee_number VARCHAR(50),
                       department VARCHAR(100),
                       job_title VARCHAR(100),

                       available BOOLEAN NOT NULL DEFAULT TRUE,
                       status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',

                       user_id BIGINT NOT NULL,

                       created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP,

                       CONSTRAINT uk_staff_employee_number
                           UNIQUE (employee_number),

                       CONSTRAINT uk_staff_user
                           UNIQUE (user_id),

                       CONSTRAINT fk_staff_user
                           FOREIGN KEY (user_id)
                               REFERENCES users(id)
                               ON DELETE RESTRICT,

                       CONSTRAINT chk_staff_status
                           CHECK (
                               status IN (
                                          'ACTIVE',
                                          'INACTIVE',
                                          'ON_LEAVE'
                                   )
                               )
);

CREATE INDEX idx_staff_department
    ON staff(department);

CREATE INDEX idx_staff_status
    ON staff(status);


-- ============================================================
-- 9. CATEGORIES
-- ============================================================

CREATE TABLE categories (
                            id BIGSERIAL PRIMARY KEY,

                            name VARCHAR(120) NOT NULL,
                            description VARCHAR(500),
                            active BOOLEAN NOT NULL DEFAULT TRUE,

                            created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                            updated_at TIMESTAMP,

                            CONSTRAINT uk_categories_name UNIQUE (name)
);


-- ============================================================
-- 10. PRIORITIES
-- ============================================================

CREATE TABLE priorities (
                            id BIGSERIAL PRIMARY KEY,

                            code VARCHAR(30) NOT NULL,
                            name VARCHAR(60) NOT NULL,
                            description VARCHAR(500),
                            rank_order INTEGER NOT NULL,
                            active BOOLEAN NOT NULL DEFAULT TRUE,

                            created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                            updated_at TIMESTAMP,

                            CONSTRAINT uk_priorities_code UNIQUE (code),
                            CONSTRAINT uk_priorities_name UNIQUE (name),

                            CONSTRAINT chk_priorities_rank_order
                                CHECK (rank_order > 0)
);


-- ============================================================
-- 11. SLA POLICIES
-- ============================================================

CREATE TABLE sla_policies (
                              id BIGSERIAL PRIMARY KEY,

                              name VARCHAR(150) NOT NULL,

                              first_response_minutes INTEGER NOT NULL,
                              resolution_minutes INTEGER NOT NULL,
                              warning_before_minutes INTEGER NOT NULL,

                              pause_when_waiting_for_customer BOOLEAN NOT NULL DEFAULT TRUE,
                              active BOOLEAN NOT NULL DEFAULT TRUE,

                              priority_id BIGINT,
                              category_id BIGINT,

                              created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                              updated_at TIMESTAMP,

                              CONSTRAINT uk_sla_policies_name UNIQUE (name),

                              CONSTRAINT fk_sla_policies_priority
                                  FOREIGN KEY (priority_id)
                                      REFERENCES priorities(id)
                                      ON DELETE SET NULL,

                              CONSTRAINT fk_sla_policies_category
                                  FOREIGN KEY (category_id)
                                      REFERENCES categories(id)
                                      ON DELETE SET NULL,

                              CONSTRAINT chk_sla_first_response_minutes
                                  CHECK (first_response_minutes > 0),

                              CONSTRAINT chk_sla_resolution_minutes
                                  CHECK (resolution_minutes > 0),

                              CONSTRAINT chk_sla_warning_before_minutes
                                  CHECK (warning_before_minutes >= 0)
);

CREATE INDEX idx_sla_policies_priority
    ON sla_policies(priority_id);

CREATE INDEX idx_sla_policies_category
    ON sla_policies(category_id);


-- ============================================================
-- 12. TICKETS
-- ============================================================

CREATE TABLE tickets (
                         id BIGSERIAL PRIMARY KEY,

                         ticket_reference VARCHAR(50) NOT NULL,
                         subject VARCHAR(250) NOT NULL,
                         description TEXT NOT NULL,

                         status VARCHAR(40) NOT NULL DEFAULT 'OPEN',

                         root_cause TEXT,
                         resolution_summary TEXT,

                         assigned_at TIMESTAMP,
                         first_response_at TIMESTAMP,
                         due_at TIMESTAMP,
                         resolved_at TIMESTAMP,
                         closed_at TIMESTAMP,

                         sla_breached BOOLEAN NOT NULL DEFAULT FALSE,
                         reopen_count INTEGER NOT NULL DEFAULT 0,

                         client_id BIGINT NOT NULL,
                         client_system_id BIGINT NOT NULL,
                         category_id BIGINT NOT NULL,
                         priority_id BIGINT NOT NULL,
                         assigned_staff_id BIGINT,
                         created_by_user_id BIGINT NOT NULL,
                         sla_policy_id BIGINT,

                         created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                         updated_at TIMESTAMP,

                         CONSTRAINT uk_tickets_reference
                             UNIQUE (ticket_reference),

                         CONSTRAINT fk_tickets_client
                             FOREIGN KEY (client_id)
                                 REFERENCES clients(id)
                                 ON DELETE RESTRICT,

                         CONSTRAINT fk_tickets_client_system
                             FOREIGN KEY (client_system_id)
                                 REFERENCES client_systems(id)
                                 ON DELETE RESTRICT,

                         CONSTRAINT fk_tickets_category
                             FOREIGN KEY (category_id)
                                 REFERENCES categories(id)
                                 ON DELETE RESTRICT,

                         CONSTRAINT fk_tickets_priority
                             FOREIGN KEY (priority_id)
                                 REFERENCES priorities(id)
                                 ON DELETE RESTRICT,

                         CONSTRAINT fk_tickets_assigned_staff
                             FOREIGN KEY (assigned_staff_id)
                                 REFERENCES staff(id)
                                 ON DELETE SET NULL,

                         CONSTRAINT fk_tickets_created_by
                             FOREIGN KEY (created_by_user_id)
                                 REFERENCES users(id)
                                 ON DELETE RESTRICT,

                         CONSTRAINT fk_tickets_sla_policy
                             FOREIGN KEY (sla_policy_id)
                                 REFERENCES sla_policies(id)
                                 ON DELETE SET NULL,

                         CONSTRAINT chk_tickets_status
                             CHECK (
                                 status IN (
                                            'OPEN',
                                            'ASSIGNED',
                                            'IN_PROGRESS',
                                            'WAITING_FOR_CUSTOMER',
                                            'ESCALATED',
                                            'RESOLVED',
                                            'REOPENED',
                                            'CLOSED',
                                            'CANCELLED'
                                     )
                                 ),

                         CONSTRAINT chk_tickets_reopen_count
                             CHECK (reopen_count >= 0)
);

CREATE INDEX idx_tickets_reference
    ON tickets(ticket_reference);

CREATE INDEX idx_tickets_status
    ON tickets(status);

CREATE INDEX idx_tickets_client
    ON tickets(client_id);

CREATE INDEX idx_tickets_client_system
    ON tickets(client_system_id);

CREATE INDEX idx_tickets_category
    ON tickets(category_id);

CREATE INDEX idx_tickets_priority
    ON tickets(priority_id);

CREATE INDEX idx_tickets_assigned_staff
    ON tickets(assigned_staff_id);

CREATE INDEX idx_tickets_created_by
    ON tickets(created_by_user_id);

CREATE INDEX idx_tickets_created_at
    ON tickets(created_at);

CREATE INDEX idx_tickets_due_at
    ON tickets(due_at);


-- ============================================================
-- 13. TICKET COMMENTS
-- ============================================================

CREATE TABLE ticket_comments (
                                 id BIGSERIAL PRIMARY KEY,

                                 message TEXT NOT NULL,
                                 visibility VARCHAR(20) NOT NULL DEFAULT 'PUBLIC',
                                 edited BOOLEAN NOT NULL DEFAULT FALSE,

                                 ticket_id BIGINT NOT NULL,
                                 author_user_id BIGINT NOT NULL,

                                 created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                 updated_at TIMESTAMP,

                                 CONSTRAINT fk_ticket_comments_ticket
                                     FOREIGN KEY (ticket_id)
                                         REFERENCES tickets(id)
                                         ON DELETE CASCADE,

                                 CONSTRAINT fk_ticket_comments_author
                                     FOREIGN KEY (author_user_id)
                                         REFERENCES users(id)
                                         ON DELETE RESTRICT,

                                 CONSTRAINT chk_ticket_comments_visibility
                                     CHECK (
                                         visibility IN (
                                                        'PUBLIC',
                                                        'INTERNAL'
                                             )
                                         )
);

CREATE INDEX idx_ticket_comments_ticket
    ON ticket_comments(ticket_id);

CREATE INDEX idx_ticket_comments_author
    ON ticket_comments(author_user_id);


-- ============================================================
-- 14. TICKET ATTACHMENTS
-- ============================================================

CREATE TABLE ticket_attachments (
                                    id BIGSERIAL PRIMARY KEY,

                                    original_filename VARCHAR(255) NOT NULL,
                                    stored_filename VARCHAR(255) NOT NULL,
                                    storage_path VARCHAR(1000) NOT NULL,
                                    content_type VARCHAR(150),
                                    file_size_bytes BIGINT NOT NULL,

                                    ticket_id BIGINT NOT NULL,
                                    uploaded_by_user_id BIGINT NOT NULL,

                                    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                    updated_at TIMESTAMP,

                                    CONSTRAINT fk_ticket_attachments_ticket
                                        FOREIGN KEY (ticket_id)
                                            REFERENCES tickets(id)
                                            ON DELETE CASCADE,

                                    CONSTRAINT fk_ticket_attachments_uploaded_by
                                        FOREIGN KEY (uploaded_by_user_id)
                                            REFERENCES users(id)
                                            ON DELETE RESTRICT,

                                    CONSTRAINT chk_ticket_attachments_file_size
                                        CHECK (file_size_bytes >= 0)
);

CREATE INDEX idx_ticket_attachments_ticket
    ON ticket_attachments(ticket_id);

CREATE INDEX idx_ticket_attachments_uploaded_by
    ON ticket_attachments(uploaded_by_user_id);


-- ============================================================
-- 15. TICKET ASSIGNMENTS
-- ============================================================

CREATE TABLE ticket_assignments (
                                    id BIGSERIAL PRIMARY KEY,

                                    assignment_type VARCHAR(30) NOT NULL,
                                    reason VARCHAR(1000),

                                    assigned_at TIMESTAMP NOT NULL,
                                    unassigned_at TIMESTAMP,

                                    ticket_id BIGINT NOT NULL,
                                    previous_staff_id BIGINT,
                                    assigned_staff_id BIGINT,
                                    assigned_by_user_id BIGINT NOT NULL,

                                    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                    updated_at TIMESTAMP,

                                    CONSTRAINT fk_ticket_assignments_ticket
                                        FOREIGN KEY (ticket_id)
                                            REFERENCES tickets(id)
                                            ON DELETE CASCADE,

                                    CONSTRAINT fk_ticket_assignments_previous_staff
                                        FOREIGN KEY (previous_staff_id)
                                            REFERENCES staff(id)
                                            ON DELETE SET NULL,

                                    CONSTRAINT fk_ticket_assignments_assigned_staff
                                        FOREIGN KEY (assigned_staff_id)
                                            REFERENCES staff(id)
                                            ON DELETE SET NULL,

                                    CONSTRAINT fk_ticket_assignments_assigned_by
                                        FOREIGN KEY (assigned_by_user_id)
                                            REFERENCES users(id)
                                            ON DELETE RESTRICT,

                                    CONSTRAINT chk_ticket_assignments_type
                                        CHECK (
                                            assignment_type IN (
                                                                'ASSIGNED',
                                                                'REASSIGNED',
                                                                'SELF_ASSIGNED',
                                                                'UNASSIGNED'
                                                )
                                            )
);

CREATE INDEX idx_ticket_assignments_ticket
    ON ticket_assignments(ticket_id);

CREATE INDEX idx_ticket_assignments_previous_staff
    ON ticket_assignments(previous_staff_id);

CREATE INDEX idx_ticket_assignments_assigned_staff
    ON ticket_assignments(assigned_staff_id);

CREATE INDEX idx_ticket_assignments_assigned_by
    ON ticket_assignments(assigned_by_user_id);


-- ============================================================
-- 16. TICKET HISTORY
-- ============================================================

CREATE TABLE ticket_history (
                                id BIGSERIAL PRIMARY KEY,

                                event_type VARCHAR(50) NOT NULL,

                                field_name VARCHAR(100),
                                old_value TEXT,
                                new_value TEXT,
                                description VARCHAR(1000),

                                ticket_id BIGINT NOT NULL,
                                performed_by_user_id BIGINT,

                                created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                updated_at TIMESTAMP,

                                CONSTRAINT fk_ticket_history_ticket
                                    FOREIGN KEY (ticket_id)
                                        REFERENCES tickets(id)
                                        ON DELETE CASCADE,

                                CONSTRAINT fk_ticket_history_performed_by
                                    FOREIGN KEY (performed_by_user_id)
                                        REFERENCES users(id)
                                        ON DELETE SET NULL,

                                CONSTRAINT chk_ticket_history_event_type
                                    CHECK (
                                        event_type IN (
                                                       'CREATED',
                                                       'UPDATED',
                                                       'STATUS_CHANGED',
                                                       'PRIORITY_CHANGED',
                                                       'ASSIGNED',
                                                       'REASSIGNED',
                                                       'COMMENT_ADDED',
                                                       'ATTACHMENT_ADDED',
                                                       'INFORMATION_REQUESTED',
                                                       'ESCALATED',
                                                       'RESOLVED',
                                                       'REOPENED',
                                                       'CLOSED',
                                                       'CANCELLED'
                                            )
                                        )
);

CREATE INDEX idx_ticket_history_ticket
    ON ticket_history(ticket_id);

CREATE INDEX idx_ticket_history_event
    ON ticket_history(event_type);

CREATE INDEX idx_ticket_history_performed_by
    ON ticket_history(performed_by_user_id);


-- ============================================================
-- 17. TICKET FEEDBACK
-- ============================================================

CREATE TABLE ticket_feedback (
                                 id BIGSERIAL PRIMARY KEY,

                                 rating INTEGER NOT NULL,
                                 comment VARCHAR(2000),
                                 satisfied BOOLEAN,

                                 ticket_id BIGINT NOT NULL,
                                 submitted_by_user_id BIGINT NOT NULL,

                                 created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                 updated_at TIMESTAMP,

                                 CONSTRAINT uk_ticket_feedback_ticket
                                     UNIQUE (ticket_id),

                                 CONSTRAINT fk_ticket_feedback_ticket
                                     FOREIGN KEY (ticket_id)
                                         REFERENCES tickets(id)
                                         ON DELETE CASCADE,

                                 CONSTRAINT fk_ticket_feedback_submitted_by
                                     FOREIGN KEY (submitted_by_user_id)
                                         REFERENCES users(id)
                                         ON DELETE RESTRICT,

                                 CONSTRAINT chk_ticket_feedback_rating
                                     CHECK (rating BETWEEN 1 AND 5)
);

CREATE INDEX idx_ticket_feedback_submitted_by
    ON ticket_feedback(submitted_by_user_id);


-- ============================================================
-- 18. NOTIFICATIONS
-- ============================================================

CREATE TABLE notifications (
                               id BIGSERIAL PRIMARY KEY,

                               notification_type VARCHAR(60) NOT NULL,
                               title VARCHAR(200) NOT NULL,
                               message TEXT NOT NULL,

                               is_read BOOLEAN NOT NULL DEFAULT FALSE,
                               read_at TIMESTAMP,

                               recipient_user_id BIGINT NOT NULL,
                               ticket_id BIGINT,

                               created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                               updated_at TIMESTAMP,

                               CONSTRAINT fk_notifications_recipient
                                   FOREIGN KEY (recipient_user_id)
                                       REFERENCES users(id)
                                       ON DELETE CASCADE,

                               CONSTRAINT fk_notifications_ticket
                                   FOREIGN KEY (ticket_id)
                                       REFERENCES tickets(id)
                                       ON DELETE SET NULL,

                               CONSTRAINT chk_notifications_type
                                   CHECK (
                                       notification_type IN (
                                                             'TICKET_CREATED',
                                                             'TICKET_ASSIGNED',
                                                             'TICKET_UPDATED',
                                                             'CUSTOMER_REPLIED',
                                                             'INFORMATION_REQUESTED',
                                                             'SLA_WARNING',
                                                             'SLA_BREACHED',
                                                             'TICKET_ESCALATED',
                                                             'TICKET_RESOLVED',
                                                             'TICKET_REOPENED',
                                                             'TICKET_CLOSED',
                                                             'GENERAL'
                                           )
                                       )
);

CREATE INDEX idx_notifications_recipient
    ON notifications(recipient_user_id);

CREATE INDEX idx_notifications_read
    ON notifications(is_read);

CREATE INDEX idx_notifications_ticket
    ON notifications(ticket_id);


-- ============================================================
-- 19. AUDIT LOGS
-- ============================================================

CREATE TABLE audit_logs (
                            id BIGSERIAL PRIMARY KEY,

                            action VARCHAR(40) NOT NULL,
                            entity_type VARCHAR(100) NOT NULL,
                            entity_id VARCHAR(100),

                            description VARCHAR(1000),
                            old_values TEXT,
                            new_values TEXT,

                            ip_address VARCHAR(60),
                            user_agent VARCHAR(1000),

                            actor_user_id BIGINT,

                            created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                            updated_at TIMESTAMP,

                            CONSTRAINT fk_audit_logs_actor
                                FOREIGN KEY (actor_user_id)
                                    REFERENCES users(id)
                                    ON DELETE SET NULL,

                            CONSTRAINT chk_audit_logs_action
                                CHECK (
                                    action IN (
                                    'CREATE',
                                    'READ',
                                    'UPDATE',
                                    'DELETE',
                                    'LOGIN',
                                    'LOGOUT',
                                    'ASSIGN',
                                    'REASSIGN',
                                    'ESCALATE',
                                    'RESOLVE',
                                    'CLOSE',
                                    'REOPEN'
                                    )
)
    );

CREATE INDEX idx_audit_logs_actor
    ON audit_logs(actor_user_id);

CREATE INDEX idx_audit_logs_entity
    ON audit_logs(entity_type, entity_id);

CREATE INDEX idx_audit_logs_action
    ON audit_logs(action);

CREATE INDEX idx_audit_logs_created_at
    ON audit_logs(created_at);


-- ============================================================
-- OPTIONAL INITIAL REFERENCE DATA
-- ============================================================

INSERT INTO roles (
    name,
    description,
    active
)
VALUES
    ('ADMIN', 'System administrator', TRUE),
    ('SUPPORT_MANAGER', 'Support team manager', TRUE),
    ('SUPPORT_AGENT', 'First-line support agent', TRUE),
    ('ENGINEER', 'Technical support engineer', TRUE),
    ('CUSTOMER', 'Customer portal user', TRUE);


INSERT INTO priorities (
    code,
    name,
    description,
    rank_order,
    active
)
VALUES
    ('LOW', 'Low', 'Low-impact support request', 1, TRUE),
    ('MEDIUM', 'Medium', 'Normal support request', 2, TRUE),
    ('HIGH', 'High', 'High-impact support issue', 3, TRUE),
    ('CRITICAL', 'Critical', 'Critical production issue', 4, TRUE);


INSERT INTO categories (
    name,
    description,
    active
)
VALUES
    ('Login Issue', 'Problems with authentication or account access', TRUE),
    ('Payment Issue', 'Problems involving payments or transactions', TRUE),
    ('Performance Issue', 'Slow response or performance degradation', TRUE),
    ('Data Issue', 'Incorrect, missing, or inconsistent data', TRUE),
    ('Feature Request', 'Request for a new system feature', TRUE),
    ('Security Incident', 'Security-related incident or concern', TRUE),
    ('General Enquiry', 'General support enquiry', TRUE);