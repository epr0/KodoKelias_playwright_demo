-- Users
INSERT INTO users (username, password, full_name, role) VALUES ('admin', 'admin123', 'Admin User', 'ADMIN');
INSERT INTO users (username, password, full_name, role) VALUES ('user', 'user123', 'Regular User', 'USER');

-- Projects
INSERT INTO projects (name, description, status, created_date) VALUES ('Website Redesign', 'Redesign the company website with modern UI', 'ACTIVE', '2026-01-15');
INSERT INTO projects (name, description, status, created_date) VALUES ('Mobile App', 'Develop a cross-platform mobile application', 'ACTIVE', '2026-02-01');
INSERT INTO projects (name, description, status, created_date) VALUES ('API Migration', 'Migrate legacy REST APIs to GraphQL', 'ON_HOLD', '2025-11-20');

-- Tasks
INSERT INTO tasks (title, description, status, priority, due_date, project_id, assigned_to) VALUES ('Design homepage mockup', 'Create wireframes and high-fidelity mockups for the new homepage', 'IN_PROGRESS', 'HIGH', '2026-03-20', 1, 1);
INSERT INTO tasks (title, description, status, priority, due_date, project_id, assigned_to) VALUES ('Implement navigation bar', 'Build responsive navigation component', 'TODO', 'MEDIUM', '2026-03-25', 1, 2);
INSERT INTO tasks (title, description, status, priority, due_date, project_id, assigned_to) VALUES ('Set up CI/CD pipeline', 'Configure GitHub Actions for automated builds', 'DONE', 'HIGH', '2026-02-28', 1, 1);
INSERT INTO tasks (title, description, status, priority, due_date, project_id, assigned_to) VALUES ('Create login screen', 'Design and implement the mobile login screen', 'TODO', 'HIGH', '2026-04-01', 2, 2);
INSERT INTO tasks (title, description, status, priority, due_date, project_id, assigned_to) VALUES ('Database schema design', 'Design the mobile app database schema', 'IN_PROGRESS', 'MEDIUM', '2026-03-18', 2, 1);
INSERT INTO tasks (title, description, status, priority, due_date, project_id, assigned_to) VALUES ('Write API documentation', 'Document all existing REST endpoints', 'TODO', 'LOW', '2026-04-15', 3, 2);
INSERT INTO tasks (title, description, status, priority, due_date, project_id, assigned_to) VALUES ('Audit legacy endpoints', 'Review and catalog all legacy API endpoints', 'DONE', 'MEDIUM', '2026-01-30', 3, 1);
INSERT INTO tasks (title, description, status, priority, due_date, project_id, assigned_to) VALUES ('Performance testing', 'Run load tests on critical endpoints', 'TODO', 'LOW', '2026-03-10', 3, 2);
