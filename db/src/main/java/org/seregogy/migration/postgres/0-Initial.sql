CREATE TYPE user_role AS ENUM ('User', 'Admin');

CREATE TABLE IF NOT EXISTS users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    email TEXT NOT NULL,
    role user_role,
    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS rooms (
	id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
	name TEXT NOT NULL,
	description TEXT,
	capacity INTEGER
);

CREATE TYPE slot_status AS ENUM ('Free', 'Busy');

CREATE TABLE IF NOT EXISTS slots (
	id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    	start_time TIME NOT NULL DEFAULT (CURRENT_TIME AT TIME ZONE 'UTC'),
    	end_time TIME NOT NULL DEFAULT (CURRENT_TIME AT TIME ZONE 'UTC'),  
	date DATE NOT NULL DEFAULT CURRENT_DATE,
	status slot_status,

	user_id UUID REFERENCES users(id),
	room_id UUID REFERENCES rooms(id)
);

CREATE TYPE booking_status AS ENUM('Active', 'Canceled');

CREATE TABLE IF NOT EXISTS bookings (
	id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
	status booking_status,
	
	user_id UUID REFERENCES users(id),
	slot_id UUID REFERENCES slots(id)
);