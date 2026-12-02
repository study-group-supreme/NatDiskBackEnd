INSERT INTO city (zip, name) VALUES ('2100', 'København Ø'), ('1674', 'København V'), ('8000', 'Aarhus C');

INSERT INTO address (street_name, street_number, city_id) VALUES
                                                              ('Enghavevej', '40', (SELECT id FROM city WHERE zip = '1674')),
                                                              ('Toldbodgade', '6', (SELECT id FROM city WHERE zip = '8000'));
INSERT INTO venue (name, capacity, venue_url, is_active, address_id) VALUES
                                                                         ('Vega', 1500, 'https://vega.dk', true, 1),
                                                                         ('Train', 250, 'https://train.dk', true, 2);