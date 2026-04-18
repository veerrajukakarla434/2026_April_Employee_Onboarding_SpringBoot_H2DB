-- Sample data for Employee Onboarding Application
-- Note: Do not specify IDs, let H2 auto-generate them

-- Insert Sample Employees
INSERT INTO employees (first_name, last_name, email, phone, date_of_birth, address, city, state, zip_code, country, department, position, joining_date, status, created_at, updated_at)
VALUES
    ('John', 'Doe', 'john.doe@example.com', '9876543210', '1990-05-15', '123 Main Street, Apartment 4B', 'Hyderabad', 'Telangana', '500001', 'India', 'Engineering', 'Senior Software Engineer', '2024-01-15', 'APPROVED', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),

    ('Jane', 'Smith', 'jane.smith@example.com', '9876543211', '1992-08-20', '456 Park Avenue, Floor 2', 'Bangalore', 'Karnataka', '560001', 'India', 'Product Management', 'Product Manager', '2024-02-01', 'SUBMITTED', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),

    ('Robert', 'Johnson', 'robert.johnson@example.com', '9876543212', '1988-03-10', '789 Oak Lane, Villa 5', 'Mumbai', 'Maharashtra', '400001', 'India', 'Sales', 'Sales Manager', '2024-03-10', 'DRAFT', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Insert Sample Work Histories
-- Assuming auto-generated employee IDs are 1, 2, 3
INSERT INTO work_histories (company_name, job_title, start_date, end_date, description, location, employee_id)
VALUES
    ('Tech Solutions Inc', 'Software Developer', '2015-06-01', '2018-05-31', 'Developed and maintained web applications using Java and Spring Boot', 'Hyderabad, India', 1),
    ('Innovative Systems Ltd', 'Senior Developer', '2018-06-01', '2021-12-31', 'Led a team of developers in building enterprise applications', 'Bangalore, India', 1),
    ('Digital Dynamics Corp', 'Tech Lead', '2022-01-01', '2023-12-31', 'Managed technical projects and mentored junior developers', 'Pune, India', 1),

    ('StartUp Ventures', 'Product Analyst', '2016-03-01', '2019-02-28', 'Analyzed market trends and customer feedback', 'Mumbai, India', 2),
    ('Growth Partners LLC', 'Associate Product Manager', '2019-03-01', '2022-08-31', 'Managed product roadmap and launched successful products', 'Bangalore, India', 2),

    ('Global Sales Corp', 'Sales Executive', '2012-01-01', '2015-12-31', 'Achieved sales targets and built client relationships', 'Delhi, India', 3),
    ('Enterprise Solutions Inc', 'Senior Sales Executive', '2016-01-01', '2020-06-30', 'Led sales initiatives and negotiated contracts', 'Mumbai, India', 3);