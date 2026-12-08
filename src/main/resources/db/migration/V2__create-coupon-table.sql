Create Extension if not exists "pgcrypto";
Create table coupon(
    id UUID default gen_random_uuid() primary key,
    discount integer not null,
    code varchar(50) not null ,
    valid timestamp not null,
    event_id UUID ,
    foreign key (event_id) references events(id) on delete cascade
);