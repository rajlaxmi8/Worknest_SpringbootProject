CREATE TABLE IF NOT EXISTS `admins", uniqueConstraints = @UniqueConstraint(columnNames = "email` (
  adminId BIGINT AUTO_INCREMENT,
  name VARCHAR(255),
  email VARCHAR(255),
  password VARCHAR(255),
  PRIMARY KEY (`adminId`)
);

CREATE TABLE IF NOT EXISTS `users", uniqueConstraints = @UniqueConstraint(columnNames = "email` (
  userId BIGINT AUTO_INCREMENT,
  name VARCHAR(255),
  email VARCHAR(255),
  password VARCHAR(255),
  PRIMARY KEY (`userId`)
);

CREATE TABLE IF NOT EXISTS `comments` (
  commentId BIGINT AUTO_INCREMENT,
  task VARCHAR(255),
  user VARCHAR(255),
  content VARCHAR(255),
  timestamp DATETIME,
  PRIMARY KEY (`commentId`)
);

CREATE TABLE IF NOT EXISTS `tasks` (
  taskId BIGINT AUTO_INCREMENT,
  title VARCHAR(255),
  description VARCHAR(255),
  assignedUser VARCHAR(255),
  startDate DATETIME,
  dueDate DATETIME,
  deadline DATETIME,
  status VARCHAR(255),
  slug VARCHAR(255),
  PRIMARY KEY (`taskId`)
);
