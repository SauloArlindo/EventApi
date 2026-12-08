Create Extension if not exists "pgcrypto";
Create table address(
    id UUID default gen_random_uuid() primary key,
    uf VARCHAR(3) not null,
    city VARCHAR(100) not null,
    event_id UUID,
    foreign key (event_id) references events(id) on delete cascade
);