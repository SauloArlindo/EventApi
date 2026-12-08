Create Extension if not exists "pgcrypto";
Create table events(
    id uuid default gen_random_uuid() primary key,
    title varchar(100) not null,
    description varchar(255) not null,
    img_url varchar(100) not null,
    event_url varchar(100) not null,
    date_event timestamp not null,
    remote boolean not null

);