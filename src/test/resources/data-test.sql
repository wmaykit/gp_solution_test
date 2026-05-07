DELETE FROM hotel_amenities;
DELETE FROM hotels;

INSERT INTO hotels (id, name, brand, city, country, street, house_number, post_code, phone)
VALUES (1, 'DoubleTree by Hilton', 'Hilton', 'Minsk', 'Belarus', 'Pobediteley Ave', 9, '220004', '+375-17-309-80-00');

INSERT INTO hotels (id, name, brand, city, country, street, house_number, post_code, phone)
VALUES (2, 'Renaissance Minsk', 'Marriott', 'Minsk', 'Belarus', 'Dzerzhinsky Ave', 15, '220036', '+375-17-309-90-99');

INSERT INTO hotels (id, name, brand, city, country, street, house_number, post_code, phone)
VALUES (3, 'City Hotel Gomel', 'Local', 'Gomel', 'Belarus', 'Sovetskaya St', 42, '246000', '+375-23-200-00-00');

INSERT INTO hotel_amenities (hotel_id, amenity_name) VALUES (1, 'WiFi');
INSERT INTO hotel_amenities (hotel_id, amenity_name) VALUES (1, 'Pool');
INSERT INTO hotel_amenities (hotel_id, amenity_name) VALUES (2, 'WiFi');
INSERT INTO hotel_amenities (hotel_id, amenity_name) VALUES (2, 'Gym');

ALTER TABLE hotels ALTER COLUMN id RESTART WITH 10;