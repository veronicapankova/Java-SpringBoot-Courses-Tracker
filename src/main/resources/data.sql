-- Insert Course Categories
INSERT INTO COURSE_CATEGORIES (CATEGORY_ID, CATEGORY_NAME) VALUES (1,
'Technology');
INSERT INTO COURSE_CATEGORIES (CATEGORY_ID, CATEGORY_NAME) VALUES (2,
'Business');
INSERT INTO COURSE_CATEGORIES (CATEGORY_ID, CATEGORY_NAME) VALUES (3,
'Health & Fitness');

-- Insert Courses
INSERT INTO COURSES (COURSE_TITLE, CATEGORY, INSTRUCTOR,
PRICE, DURATION, PLATFORM, DESCRIPTION)
VALUES ('Java Programming', 'Technology', 'John Doe', 99.99, 15.5, 'Udemy',
'Comprehensive Java course.');
INSERT INTO COURSES (COURSE_TITLE, CATEGORY, INSTRUCTOR,
PRICE, DURATION, PLATFORM, DESCRIPTION)
VALUES ('Digital Marketing Basics', 'Business', 'Jane Smith', 79.99, 12.0, 'Coursera',
'Intro to digital marketing.');
INSERT INTO COURSES (COURSE_TITLE, CATEGORY, INSTRUCTOR,
PRICE, DURATION, PLATFORM, DESCRIPTION)
VALUES ('Yoga for Beginners', 'Health & Fitness', 'Arjun Patel', 59.99, 8.0, 'YouTube',
'Start your yoga journey.');

INSERT INTO sec_user (email, encryptedPassword, enabled) --password: admin
VALUES ('veronica', '{bcrypt}$2a$12$JqwMzK7hgtH/wiImX8U3JeU.B5Tia4oJ0NrrTv6lnCEccZEqM2vhW', 1);
INSERT INTO sec_user (email, encryptedPassword, enabled) -- password: user
VALUES ('user1', '{bcrypt}$2a$12$DQAxekesJK8DjWkF3Rgixe1Fsluk.riX6/PfpUD0wm2tr2UbU4tIa', 1);

INSERT INTO sec_role (roleName)
VALUES ('ROLE_ADMIN');
INSERT INTO sec_role (roleName)
VALUES ('ROLE_USER');

INSERT INTO user_role (userId, roleId)
VALUES (1, 1);
INSERT INTO user_role (userId, roleId)
VALUES (2, 2);