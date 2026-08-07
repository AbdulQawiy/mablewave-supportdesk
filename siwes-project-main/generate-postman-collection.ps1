$ErrorActionPreference = 'Stop'

$baseUrl = '{{baseUrl}}'

$bodies = @{
    Category = @{ name = 'Technical Support'; description = 'Technical support requests'; active = $true }
    Client = @{ companyName = 'Acme Ltd'; contactPerson = 'Jane Doe'; email = 'jane@acme.example'; phoneNumber = '+2348012345678'; address = 'Lagos, Nigeria'; status = 'ACTIVE' }
    ClientSystem = @{ systemName = 'Customer Portal'; description = 'Customer-facing portal'; environment = 'PRODUCTION'; applicationUrl = 'https://portal.example.com'; status = 'ACTIVE'; clientId = 1 }
    Notification = @{ notificationType = 'GENERAL'; title = 'Ticket update'; message = 'Your ticket has been updated.'; read = $false; recipientId = 1; ticketId = 1 }
    Permission = @{ name = 'TICKET_READ'; description = 'View tickets' }
    Priority = @{ code = 'HIGH'; name = 'High'; description = 'High-priority request'; rankOrder = 1; active = $true }
    Role = @{ name = 'Support Agent'; description = 'Handles support tickets'; active = $true; permissionIds = @(1) }
    SlaPolicy = @{ name = 'High Priority SLA'; firstResponseMinutes = 30; resolutionMinutes = 240; warningBeforeMinutes = 30; pauseWhenWaitingForCustomer = $true; active = $true; priorityId = 1; categoryId = 1 }
    Staff = @{ employeeNumber = 'EMP-001'; department = 'Support'; jobTitle = 'Support Engineer'; available = $true; status = 'ACTIVE'; userId = 1 }
    TicketAssignment = @{ assignmentType = 'ASSIGNED'; reason = 'Assigned to available agent'; ticketId = 1; previousStaffId = $null; assignedStaffId = 1; assignedById = 1 }
    TicketAttachment = @{ originalFilename = 'screenshot.png'; storedFilename = 'uuid-screenshot.png'; storagePath = '/uploads/uuid-screenshot.png'; contentType = 'image/png'; fileSizeBytes = 102400; ticketId = 1; uploadedById = 1 }
    TicketComment = @{ message = 'We are investigating this issue.'; visibility = 'PUBLIC'; ticketId = 1; authorId = 1 }
    TicketFeedback = @{ rating = 5; comment = 'Excellent support'; satisfied = $true; ticketId = 1; submittedById = 1 }
    Ticket = @{ subject = 'Unable to log in'; description = 'The login page rejects valid credentials.'; rootCause = $null; resolutionSummary = $null; clientId = 1; clientSystemId = 1; categoryId = 1; priorityId = 1; assignedStaffId = 1; createdById = 1 }
    User = @{ fullName = 'Jane Doe'; email = 'jane.doe@example.com'; password = 'Password123!'; phoneNumber = '+2348012345678'; status = 'ACTIVE'; roleIds = @(1) }
}

function New-Endpoint {
    param([string]$Name, [string]$Method, [string]$Path, [string]$BodyKey)

    $pathAndQuery = $Path -split '\?', 2
    $urlPath = $pathAndQuery[0]
    $pathSegments = @($urlPath.Trim('/') -split '/')
    $queryParameters = @()

    if ($pathAndQuery.Count -eq 2) {
        foreach ($pair in ($pathAndQuery[1] -split '&')) {
            $keyValue = $pair -split '=', 2
            $queryParameters += [ordered]@{
                key = $keyValue[0]
                value = if ($keyValue.Count -eq 2) { $keyValue[1] } else { '' }
            }
        }
    }

    $url = [ordered]@{
        raw = "$baseUrl$Path"
        host = @('{{baseUrl}}')
        path = $pathSegments
    }
    if ($queryParameters.Count -gt 0) {
        $url.query = $queryParameters
    }

    $request = [ordered]@{
        method = $Method
        header = @()
        description = "$Method $urlPath"
        url = $url
    }
    if ($BodyKey) {
        $request.header = @([ordered]@{
            key = 'Content-Type'
            value = 'application/json'
            type = 'text'
        })
        $request.body = [ordered]@{
            mode = 'raw'
            raw = ($bodies[$BodyKey] | ConvertTo-Json -Depth 10)
            options = @{ raw = @{ language = 'json' } }
        }
    }
    return [ordered]@{ name = $Name; request = $request; response = @() }
}

function New-Folder {
    param([string]$Name, [array]$Endpoints)
    return @{ name = $Name; item = $Endpoints }
}

$folders = @(
    New-Folder 'Users' @(
        New-Endpoint 'Create user' 'POST' '/api/users' 'User'
        New-Endpoint 'Get user by ID' 'GET' '/api/users/{{userId}}'
        New-Endpoint 'Get all users' 'GET' '/api/users'
        New-Endpoint 'Update user' 'PUT' '/api/users/{{userId}}' 'User'
        New-Endpoint 'Delete user' 'DELETE' '/api/users/{{userId}}'
    )
    New-Folder 'Roles' @(
        New-Endpoint 'Create role' 'POST' '/api/roles' 'Role'
        New-Endpoint 'Get role by ID' 'GET' '/api/roles/{{roleId}}'
        New-Endpoint 'Get all roles' 'GET' '/api/roles'
        New-Endpoint 'Update role' 'PUT' '/api/roles/{{roleId}}' 'Role'
        New-Endpoint 'Delete role' 'DELETE' '/api/roles/{{roleId}}'
    )
    New-Folder 'Permissions' @(
        New-Endpoint 'Create permission' 'POST' '/api/permissions' 'Permission'
        New-Endpoint 'Get permission by ID' 'GET' '/api/permissions/{{permissionId}}'
        New-Endpoint 'Get all permissions' 'GET' '/api/permissions'
        New-Endpoint 'Update permission' 'PUT' '/api/permissions/{{permissionId}}' 'Permission'
        New-Endpoint 'Delete permission' 'DELETE' '/api/permissions/{{permissionId}}'
    )
    New-Folder 'Clients' @(
        New-Endpoint 'Create client' 'POST' '/api/clients' 'Client'
        New-Endpoint 'Get client by ID' 'GET' '/api/clients/{{clientId}}'
        New-Endpoint 'Get all clients' 'GET' '/api/clients'
        New-Endpoint 'Update client' 'PUT' '/api/clients/{{clientId}}' 'Client'
        New-Endpoint 'Delete client' 'DELETE' '/api/clients/{{clientId}}'
    )
    New-Folder 'Client Systems' @(
        New-Endpoint 'Create client system' 'POST' '/api/client-systems' 'ClientSystem'
        New-Endpoint 'Get client system by ID' 'GET' '/api/client-systems/{{clientSystemId}}'
        New-Endpoint 'Get all client systems' 'GET' '/api/client-systems'
        New-Endpoint 'Update client system' 'PUT' '/api/client-systems/{{clientSystemId}}' 'ClientSystem'
        New-Endpoint 'Delete client system' 'DELETE' '/api/client-systems/{{clientSystemId}}'
    )
    New-Folder 'Categories' @(
        New-Endpoint 'Create category' 'POST' '/api/categories' 'Category'
        New-Endpoint 'Get category by ID' 'GET' '/api/categories/{{categoryId}}'
        New-Endpoint 'Get all categories' 'GET' '/api/categories'
        New-Endpoint 'Update category' 'PUT' '/api/categories/{{categoryId}}' 'Category'
        New-Endpoint 'Delete category' 'DELETE' '/api/categories/{{categoryId}}'
    )
    New-Folder 'Priorities' @(
        New-Endpoint 'Create priority' 'POST' '/api/priorities' 'Priority'
        New-Endpoint 'Get priority by ID' 'GET' '/api/priorities/{{priorityId}}'
        New-Endpoint 'Get all priorities' 'GET' '/api/priorities'
        New-Endpoint 'Update priority' 'PUT' '/api/priorities/{{priorityId}}' 'Priority'
        New-Endpoint 'Delete priority' 'DELETE' '/api/priorities/{{priorityId}}'
    )
    New-Folder 'Staff' @(
        New-Endpoint 'Create staff' 'POST' '/api/staff' 'Staff'
        New-Endpoint 'Get staff by ID' 'GET' '/api/staff/{{staffId}}'
        New-Endpoint 'Get all staff' 'GET' '/api/staff'
        New-Endpoint 'Update staff' 'PUT' '/api/staff/{{staffId}}' 'Staff'
        New-Endpoint 'Delete staff' 'DELETE' '/api/staff/{{staffId}}'
    )
    New-Folder 'SLA Policies' @(
        New-Endpoint 'Create SLA policy' 'POST' '/api/sla-policies' 'SlaPolicy'
        New-Endpoint 'Get all SLA policies' 'GET' '/api/sla-policies'
        New-Endpoint 'Get SLA policy by ID' 'GET' '/api/sla-policies/{{slaPolicyId}}'
        New-Endpoint 'Get active SLA policies' 'GET' '/api/sla-policies/active'
        New-Endpoint 'Get SLA policies by priority' 'GET' '/api/sla-policies/priority/{{priorityId}}'
        New-Endpoint 'Get SLA policies by category' 'GET' '/api/sla-policies/category/{{categoryId}}'
        New-Endpoint 'Update SLA policy' 'PUT' '/api/sla-policies/{{slaPolicyId}}' 'SlaPolicy'
        New-Endpoint 'Delete SLA policy' 'DELETE' '/api/sla-policies/{{slaPolicyId}}'
    )
    New-Folder 'Tickets' @(
        New-Endpoint 'Create ticket' 'POST' '/api/tickets' 'Ticket'
        New-Endpoint 'Get ticket by ID' 'GET' '/api/tickets/{{ticketId}}'
        New-Endpoint 'Get ticket by reference' 'GET' '/api/tickets/reference/{{ticketReference}}'
        New-Endpoint 'Get all tickets' 'GET' '/api/tickets?page={{page}}&size={{pageSize}}&sort=createdAt,desc'
        New-Endpoint 'Get tickets by status' 'GET' '/api/tickets/status/{{ticketStatus}}?page={{page}}&size={{pageSize}}'
        New-Endpoint 'Get tickets by client' 'GET' '/api/tickets/client/{{clientId}}?page={{page}}&size={{pageSize}}'
        New-Endpoint 'Get tickets by assigned staff' 'GET' '/api/tickets/staff/{{staffId}}?page={{page}}&size={{pageSize}}'
        New-Endpoint 'Update ticket' 'PUT' '/api/tickets/{{ticketId}}' 'Ticket'
        New-Endpoint 'Assign ticket' 'PUT' '/api/tickets/{{ticketId}}/assign/{{staffId}}'
        New-Endpoint 'Change ticket status' 'PUT' '/api/tickets/{{ticketId}}/status/{{ticketStatus}}'
    )
    New-Folder 'Ticket Assignments' @(
        New-Endpoint 'Assign ticket (assignment record)' 'POST' '/api/ticket-assignments' 'TicketAssignment'
        New-Endpoint 'Get assignment by ID' 'GET' '/api/ticket-assignments/{{assignmentId}}'
        New-Endpoint 'Get assignments by ticket' 'GET' '/api/ticket-assignments/ticket/{{ticketId}}'
        New-Endpoint 'Get assignments by staff' 'GET' '/api/ticket-assignments/staff/{{staffId}}'
    )
    New-Folder 'Ticket Comments' @(
        New-Endpoint 'Add comment' 'POST' '/api/ticket-comments' 'TicketComment'
        New-Endpoint 'Get comment by ID' 'GET' '/api/ticket-comments/{{commentId}}'
        New-Endpoint 'Get comments by ticket' 'GET' '/api/ticket-comments/ticket/{{ticketId}}'
        New-Endpoint 'Update comment' 'PUT' '/api/ticket-comments/{{commentId}}' 'TicketComment'
        New-Endpoint 'Delete comment' 'DELETE' '/api/ticket-comments/{{commentId}}'
    )
    New-Folder 'Ticket Attachments' @(
        New-Endpoint 'Create attachment metadata' 'POST' '/api/ticket-attachments' 'TicketAttachment'
        New-Endpoint 'Get attachment by ID' 'GET' '/api/ticket-attachments/{{attachmentId}}'
        New-Endpoint 'Get attachments by ticket' 'GET' '/api/ticket-attachments/ticket/{{ticketId}}'
        New-Endpoint 'Delete attachment' 'DELETE' '/api/ticket-attachments/{{attachmentId}}'
    )
    New-Folder 'Ticket Feedback' @(
        New-Endpoint 'Submit feedback' 'POST' '/api/ticket-feedback' 'TicketFeedback'
        New-Endpoint 'Get feedback by ID' 'GET' '/api/ticket-feedback/{{feedbackId}}'
        New-Endpoint 'Get feedback by ticket' 'GET' '/api/ticket-feedback/ticket/{{ticketId}}'
        New-Endpoint 'Get all feedback' 'GET' '/api/ticket-feedback'
        New-Endpoint 'Get average rating' 'GET' '/api/ticket-feedback/average-rating'
    )
    New-Folder 'Ticket History' @(
        New-Endpoint 'Get ticket history' 'GET' '/api/ticket-history/ticket/{{ticketId}}'
    )
    New-Folder 'Notifications' @(
        New-Endpoint 'Create notification' 'POST' '/api/notifications' 'Notification'
        New-Endpoint 'Get notification by ID' 'GET' '/api/notifications/{{notificationId}}'
        New-Endpoint 'Get notifications by recipient' 'GET' '/api/notifications/recipient/{{recipientId}}'
        New-Endpoint 'Get unread notifications' 'GET' '/api/notifications/recipient/{{recipientId}}/unread'
        New-Endpoint 'Mark notification as read' 'PUT' '/api/notifications/{{notificationId}}/read'
        New-Endpoint 'Count unread notifications' 'GET' '/api/notifications/recipient/{{recipientId}}/count'
    )
    New-Folder 'Audit Logs' @(
        New-Endpoint 'Get audit log by ID' 'GET' '/api/audit-logs/{{auditLogId}}'
        New-Endpoint 'Get audit logs by actor' 'GET' '/api/audit-logs/actor/{{actorId}}'
        New-Endpoint 'Get audit logs by action' 'GET' '/api/audit-logs/action/{{auditAction}}'
        New-Endpoint 'Get audit logs by entity' 'GET' '/api/audit-logs/entity?entityType={{entityType}}&entityId={{entityId}}'
        New-Endpoint 'Get audit logs between dates' 'GET' '/api/audit-logs/between?startDate={{startDate}}&endDate={{endDate}}'
    )
)

$variables = @(
    @{ key = 'baseUrl'; value = 'http://localhost:8095'; type = 'string' }
    @{ key = 'page'; value = '0'; type = 'string' }
    @{ key = 'pageSize'; value = '20'; type = 'string' }
    @{ key = 'ticketStatus'; value = 'OPEN'; type = 'string' }
    @{ key = 'ticketReference'; value = 'TKT-001'; type = 'string' }
    @{ key = 'auditAction'; value = 'CREATE'; type = 'string' }
    @{ key = 'entityType'; value = 'Ticket'; type = 'string' }
    @{ key = 'entityId'; value = '1'; type = 'string' }
    @{ key = 'startDate'; value = '2026-01-01T00:00:00'; type = 'string' }
    @{ key = 'endDate'; value = '2026-12-31T23:59:59'; type = 'string' }
)

foreach ($name in @('userId','roleId','permissionId','clientId','clientSystemId','categoryId','priorityId','staffId','slaPolicyId','ticketId','assignmentId','commentId','attachmentId','feedbackId','notificationId','recipientId','auditLogId','actorId')) {
    $variables += @{ key = $name; value = '1'; type = 'string' }
}

$collection = [ordered]@{
    info = [ordered]@{
        _postman_id = 'bcd67443-07cc-49ee-a36c-f6a826832124'
        name = 'SIWES Ticketing API'
        description = 'All Spring MVC controller endpoints in the SIWES Ticketing project. Example bodies follow the request DTOs. Start the app locally and adjust collection variables as records are created.'
        schema = 'https://schema.getpostman.com/json/collection/v2.1.0/collection.json'
    }
    item = $folders
    variable = $variables
}

$outputPath = Join-Path $PSScriptRoot 'SIWES-Ticketing-API-v2.postman_collection.json'
$collection | ConvertTo-Json -Depth 20 | Set-Content -LiteralPath $outputPath -Encoding utf8
Write-Output "Generated $outputPath"
