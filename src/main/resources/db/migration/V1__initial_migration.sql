CREATE TABLE users (
  user_id bigint NOT NULL AUTO_INCREMENT,
  user_name varchar(255) NOT NULL,
  email varchar(255) NOT NULL,
  created_at datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (user_id),
  UNIQUE KEY email_UNIQUE (email)
);

CREATE TABLE reels (
  reel_id bigint NOT NULL AUTO_INCREMENT,
  user_id bigint NOT NULL,
  video_url varchar(255) NOT NULL,
  caption varchar(255) DEFAULT NULL,
  created_at datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  visibility varchar(20) NOT NULL DEFAULT 'PUBLIC',
  PRIMARY KEY (reel_id),
  KEY fk_reel_user_idx (user_id),
  CONSTRAINT fk_reel_user FOREIGN KEY (user_id) REFERENCES users (user_id) ON DELETE CASCADE
);

CREATE TABLE reel_like (
  like_id bigint NOT NULL AUTO_INCREMENT,
  reel_id bigint NOT NULL,
  user_id bigint NOT NULL,
  created_at datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (like_id),
  UNIQUE KEY unique_reel_user_like (reel_id,user_id),
  KEY fk_like_reel_idx (reel_id),
  KEY fk_like_user_idx (user_id),
  CONSTRAINT fk_like_reel FOREIGN KEY (reel_id) REFERENCES reels (reel_id) ON DELETE CASCADE,
  CONSTRAINT fk_like_user FOREIGN KEY (user_id) REFERENCES users (user_id) ON DELETE CASCADE
);

CREATE TABLE reel_comment (
  comment_id bigint NOT NULL AUTO_INCREMENT,
  reel_id bigint NOT NULL,
  user_id bigint NOT NULL,
  parent_comment_id bigint DEFAULT NULL,
  comment_text varchar(500) NOT NULL,
  created_at datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (comment_id),
  KEY fk_comment_reel_idx (reel_id),
  KEY fk_comment_user_idx (user_id),
  KEY fk_comment_parent_idx (parent_comment_id),
  CONSTRAINT fk_comment_parent FOREIGN KEY (parent_comment_id) REFERENCES reel_comment (comment_id) ON DELETE CASCADE,
  CONSTRAINT fk_comment_reel FOREIGN KEY (reel_id) REFERENCES reels (reel_id) ON DELETE CASCADE,
  CONSTRAINT fk_comment_user FOREIGN KEY (user_id) REFERENCES users (user_id) ON DELETE CASCADE
);


