CREATE TABLE IF NOT EXISTS schedules (
	id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

	days_of_week integer[],
	start_time TIME NOT NULL DEFAULT (CURRENT_TIME AT TIME ZONE 'UTC'),
	end_time TIME NOT NULL DEFAULT (CURRENT_TIME AT TIME ZONE 'UTC'), 

	room_id UUID REFERENCES rooms(id)
);