-- Create Categories First
INSERT INTO category (id, name) VALUES (1, 'Development');
INSERT INTO category (id, name) VALUES (2, 'Bug Fixes');

-- Create Tasks linked to those Categories
INSERT INTO task (title, description, priority, category_id)
VALUES ('Fix Bug 23', 'Fix the 404 error in the controller', 'LOW', 2);
INSERT INTO task (title, description, priority, category_id)
VALUES ('Setup GitHub', 'Push code to repository', 'HIGH', 1);