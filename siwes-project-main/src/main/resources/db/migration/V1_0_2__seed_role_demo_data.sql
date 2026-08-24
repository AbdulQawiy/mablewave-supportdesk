-- Stable demonstration records used by the role-based presentation frontend.
INSERT INTO users (full_name, email, password, phone_number, status)
VALUES
    ('Amina Yusuf', 'admin@mablewave.demo', 'Admin@2026', '+2348000000001', 'ACTIVE'),
    ('David Eze', 'agent@mablewave.demo', 'Agent@2026', '+2348000000002', 'ACTIVE'),
    ('Chidinma Obi', 'manager@mablewave.demo', 'Manager@2026', '+2348000000003', 'ACTIVE'),
    ('Ada Okafor', 'customer@mablewave.demo', 'Customer@2026', '+2348000000004', 'ACTIVE')
ON CONFLICT (email) DO NOTHING;

INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id
FROM (VALUES
    ('admin@mablewave.demo', 'ADMIN'),
    ('agent@mablewave.demo', 'SUPPORT_AGENT'),
    ('manager@mablewave.demo', 'SUPPORT_MANAGER'),
    ('customer@mablewave.demo', 'CUSTOMER')
) AS mapping(email, role_name)
JOIN users u ON u.email = mapping.email
JOIN roles r ON r.name = mapping.role_name
ON CONFLICT (user_id, role_id) DO NOTHING;

INSERT INTO staff (employee_number, department, job_title, available, status, user_id)
SELECT seed.employee_number, seed.department, seed.job_title, TRUE, 'ACTIVE', u.id
FROM (VALUES
    ('MW-001', 'Technology', 'System Administrator', 'admin@mablewave.demo'),
    ('MW-002', 'Customer Success', 'Support Agent', 'agent@mablewave.demo'),
    ('MW-003', 'Customer Success', 'Support Manager', 'manager@mablewave.demo')
) AS seed(employee_number, department, job_title, email)
JOIN users u ON u.email = seed.email
ON CONFLICT (user_id) DO NOTHING;

INSERT INTO clients (company_name, contact_person, email, phone_number, address, status)
VALUES ('Acme Finance', 'Ada Okafor', 'support@acme.demo', '+2348032004410', 'Lagos, Nigeria', 'ACTIVE')
ON CONFLICT (email) DO NOTHING;

INSERT INTO client_systems (system_name, description, environment, application_url, status, client_id)
SELECT seed.system_name, seed.description, seed.environment, seed.application_url, 'ACTIVE', c.id
FROM (VALUES
    ('PayFlow Core', 'Payment reconciliation platform', 'PRODUCTION', 'https://payflow.example'),
    ('Client Portal', 'Customer self-service portal', 'PRODUCTION', 'https://portal.example')
) AS seed(system_name, description, environment, application_url)
JOIN clients c ON c.email = 'support@acme.demo'
ON CONFLICT (client_id, system_name) DO NOTHING;

INSERT INTO tickets (
    ticket_reference, subject, description, status, due_at, sla_breached,
    client_id, client_system_id, category_id, priority_id, assigned_staff_id,
    created_by_user_id, created_at
)
SELECT
    'MW-2026-1042',
    'Payment reconciliation totals do not match',
    'Daily settlement total differs from the transaction report after yesterday''s close.',
    'IN_PROGRESS', CURRENT_TIMESTAMP + INTERVAL '8 hours', FALSE,
    c.id, cs.id, cat.id, p.id, s.id, customer.id,
    CURRENT_TIMESTAMP - INTERVAL '2 hours'
FROM clients c
JOIN client_systems cs ON cs.client_id = c.id AND cs.system_name = 'PayFlow Core'
JOIN categories cat ON cat.name = 'Data Issue'
JOIN priorities p ON p.code = 'CRITICAL'
JOIN users customer ON customer.email = 'customer@mablewave.demo'
JOIN users agent ON agent.email = 'agent@mablewave.demo'
JOIN staff s ON s.user_id = agent.id
WHERE c.email = 'support@acme.demo'
ON CONFLICT (ticket_reference) DO NOTHING;

INSERT INTO tickets (
    ticket_reference, subject, description, status, due_at, sla_breached,
    client_id, client_system_id, category_id, priority_id,
    created_by_user_id, created_at
)
SELECT
    'MW-2026-1043',
    'New user cannot complete first login',
    'The activation link returns an expired-token response.',
    'OPEN', CURRENT_TIMESTAMP + INTERVAL '24 hours', FALSE,
    c.id, cs.id, cat.id, p.id, customer.id,
    CURRENT_TIMESTAMP - INTERVAL '1 day'
FROM clients c
JOIN client_systems cs ON cs.client_id = c.id AND cs.system_name = 'Client Portal'
JOIN categories cat ON cat.name = 'Login Issue'
JOIN priorities p ON p.code = 'MEDIUM'
JOIN users customer ON customer.email = 'customer@mablewave.demo'
WHERE c.email = 'support@acme.demo'
ON CONFLICT (ticket_reference) DO NOTHING;

INSERT INTO ticket_comments (message, visibility, ticket_id, author_user_id)
SELECT 'We reproduced the discrepancy and are reviewing the settlement batch.', 'PUBLIC', t.id, u.id
FROM tickets t
JOIN users u ON u.email = 'agent@mablewave.demo'
WHERE t.ticket_reference = 'MW-2026-1042'
  AND NOT EXISTS (
      SELECT 1 FROM ticket_comments tc
      WHERE tc.ticket_id = t.id AND tc.message = 'We reproduced the discrepancy and are reviewing the settlement batch.'
  );
