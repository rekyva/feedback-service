create table if not exists feedback (
    id bigint auto_increment primary key,
    created_at timestamp,
    name varchar(100),
    email varchar(100),
    contact_type varchar(50),
    message varchar(1000)
);