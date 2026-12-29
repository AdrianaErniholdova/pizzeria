-- Demo data for pizzeria database
-- All demo accounts use password: Heslo123
SET NAMES utf8mb4;
USE `pizzeria`;

INSERT INTO `role` (`id`, `name`) VALUES
  (1, 'ROLE_CUSTOMER'),
  (2, 'ROLE_COOK'),
  (3, 'ROLE_COURIER');

INSERT INTO `user` (`id`, `first_name`, `last_name`, `email`, `password`, `phone`, `created_at`, `updated_at`) VALUES
  (1, 'Jana', 'Nováková', 'jana.novakova@example.sk', '$2a$10$KSPyR75RJaUV07jiTiJNHuC8ENBOpjXK.q7yBnEssS1o0Cy1PkWOu', '+421900111001', '2026-11-01 09:00:00', '2026-11-01 09:00:00'),
  (2, 'Peter', 'Kováč', 'peter.kovac@example.sk', '$2a$10$KSPyR75RJaUV07jiTiJNHuC8ENBOpjXK.q7yBnEssS1o0Cy1PkWOu', '+421900111002', '2026-11-01 09:00:00', '2026-11-01 09:00:00'),
  (3, 'Mária', 'Horváthová', 'maria.horvathova@pizzeria.sk', '$2a$10$KSPyR75RJaUV07jiTiJNHuC8ENBOpjXK.q7yBnEssS1o0Cy1PkWOu', '+421900222001', '2026-11-01 09:00:00', '2026-11-01 09:00:00'),
  (4, 'Tomáš', 'Baláž', 'tomas.balaz@pizzeria.sk', '$2a$10$KSPyR75RJaUV07jiTiJNHuC8ENBOpjXK.q7yBnEssS1o0Cy1PkWOu', '+421900222002', '2026-11-01 09:00:00', '2026-11-01 09:00:00'),
  (5, 'Martin', 'Šimko', 'martin.simko@pizzeria.sk', '$2a$10$KSPyR75RJaUV07jiTiJNHuC8ENBOpjXK.q7yBnEssS1o0Cy1PkWOu', '+421900333001', '2026-11-01 09:00:00', '2026-11-01 09:00:00'),
  (6, 'Lucia', 'Králiková', 'lucia.kralikova@pizzeria.sk', '$2a$10$KSPyR75RJaUV07jiTiJNHuC8ENBOpjXK.q7yBnEssS1o0Cy1PkWOu', '+421900333002', '2026-11-01 09:00:00', '2026-11-01 09:00:00');

INSERT INTO `user_role` (`user_id`, `role_id`) VALUES
  (1, 1),
  (2, 1),
  (3, 2),
  (3, 1),
  (4, 2),
  (4, 1),
  (5, 3),
  (5, 1),
  (6, 3),
  (6, 1);

INSERT INTO `address` (`id`, `user_id`, `street`, `city`, `house_number`, `zip_code`, `is_default`, `created_at`, `updated_at`) VALUES
  (1, 1, 'Štefánikova trieda', 'Nitra', '15', '949 01', 1, '2026-11-01 09:05:00', '2026-11-01 09:05:00'),
  (2, 1, 'Mostná', 'Nitra', '8', '949 01', 0, '2026-11-01 09:05:00', '2026-11-01 09:05:00'),
  (3, 2, 'Farská', 'Nitra', '3', '949 01', 1, '2026-11-01 09:05:00', '2026-11-01 09:05:00'),
  (4, 2, 'Hlavná', 'Nitra', '22', '949 01', 0, '2026-11-01 09:05:00', '2026-11-01 09:05:00'),
  (5, 3, 'Kupecká', 'Nitra', '12', '949 01', 1, '2026-11-01 09:05:00', '2026-11-01 09:05:00'),
  (6, 4, 'Chmeľová', 'Nitra', '5', '949 01', 1, '2026-11-01 09:05:00', '2026-11-01 09:05:00'),
  (7, 5, 'Lipová', 'Nitra', '30', '949 01', 1, '2026-11-01 09:05:00', '2026-11-01 09:05:00'),
  (8, 6, 'Župné námestie', 'Nitra', '2', '949 01', 1, '2026-11-01 09:05:00', '2026-11-01 09:05:00');

INSERT INTO `pizza_size` (`id`, `name`, `diameter_cm`) VALUES
  (1, 'Malá', 24),
  (2, 'Stredná', 32),
  (3, 'Veľká', 40);

INSERT INTO `ingredient` (`id`, `name`, `dietary_type`, `base_type`, `description`) VALUES
  (1, 'Paradajková omáčka', 'VEGAN', 'TOMATO', 'Klasický paradajkový základ'),
  (2, 'Smotanový základ', 'VEGETARIAN', 'CREAM', 'Jemný smotanový základ'),
  (3, 'Mozzarella', 'VEGETARIAN', NULL, 'Strúhaná mozzarella'),
  (4, 'Šunka', 'REGULAR', NULL, 'Údená šunka'),
  (5, 'Šampiňóny', 'VEGAN', NULL, 'Čerstvé šampiňóny'),
  (6, 'Saláma', 'REGULAR', NULL, 'Krájaná saláma'),
  (7, 'Kukurica', 'VEGAN', NULL, NULL),
  (8, 'Cibuľa', 'VEGAN', NULL, NULL),
  (9, 'Olivy', 'VEGAN', NULL, 'Čierne olivy'),
  (10, 'Paprika', 'VEGAN', NULL, NULL),
  (11, 'Bazalka', 'VEGAN', NULL, 'Čerstvá bazalka'),
  (12, 'Ananás', 'VEGAN', NULL, NULL),
  (13, 'Slanina', 'REGULAR', NULL, 'Chrumkavá slanina'),
  (14, 'Rukola', 'VEGAN', NULL, NULL),
  (15, 'Parmezán', 'VEGETARIAN', NULL, 'Strúhaný parmezán'),
  (16, 'Morské plody', 'REGULAR', NULL, 'Krevety, mušle a kalamáre'),
  (17, 'Gorgonzola', 'VEGETARIAN', NULL, 'Modrý syr'),
  (18, 'Ricotta', 'VEGETARIAN', NULL, 'Jemný čerstvý syr'),
  (19, 'Oregano', 'VEGAN', NULL, 'Sušené oregano'),
  (20, 'Prosciutto', 'REGULAR', NULL, 'Sušená talianska šunka'),
  (21, 'Niva', 'VEGETARIAN', NULL, 'Syr s modrou plesňou'),
  (22, 'Čerstvá paradajka', 'VEGAN', NULL, 'Plátky čerstvej paradajky'),
  (23, 'Brokolica', 'VEGAN', NULL, NULL),
  (24, 'Klobása', 'REGULAR', NULL, 'Údená klobása'),
  (25, 'Chilli papričky', 'VEGAN', NULL, 'Pálivé chilli papričky'),
  (26, 'Červená fazuľa', 'VEGAN', NULL, NULL),
  (27, 'Vajce', 'VEGETARIAN', NULL, NULL),
  (28, 'Bryndza', 'VEGETARIAN', NULL, 'Slovenská bryndza'),
  (29, 'Cesnak', 'VEGAN', NULL, NULL);

INSERT INTO `tag` (`id`, `name`, `slug`) VALUES
  (1, 'Morské plody', 'morske-plody'),
  (2, 'Vegetariánska', 'vegetarianska'),
  (3, 'Mäsová', 'masova'),
  (4, 'Pikantná', 'pikantna'),
  (5, 'Bestseller', 'bestseller');

INSERT INTO `pizza` (`id`, `name`, `slug`, `description`, `image_url`) VALUES
  (1, 'Margherita', 'margherita', 'Klasika z paradajkového základu, mozzarelly a oregana.', '/images/pizzas/margherita.webp'),
  (2, 'Di Parma', 'di-parma', 'Paradajková pizza s mozzarellou, prosciuttom, čerstvou paradajkou a rukolou.', '/images/pizzas/di-parma.webp'),
  (3, 'Di Mare', 'di-mare', 'Paradajková pizza s mozzarellou, morskými plodmi a čiernymi olivami.', '/images/pizzas/di-mare.webp'),
  (4, 'Mexicana', 'mexicana', 'Pikantná pizza so slaninou, klobásou, chilli papričkami, kukuricou, olivami a červenou fazuľou.', '/images/pizzas/mexicana.webp'),
  (5, 'Vegetariana', 'vegetariana', 'Bezmäsitá pizza s mozzarellou, šampiňónmi, kukuricou, olivami, čerstvou paradajkou a brokolicou.', '/images/pizzas/vegetariana.webp'),
  (6, 'Hawaii', 'hawaii', 'Šunka, ananás a mozzarella na paradajkovom základe.', '/images/pizzas/hawaii.webp'),
  (7, 'Bianca', 'bianca', 'Smotanová pizza s mozzarellou, prosciuttom a nivou.', '/images/pizzas/bianca.webp'),
  (8, 'O Sole Mio', 'o-sole-mio', 'Paradajková pizza s mozzarellou, šunkou, salámou, slaninou a vajcom.', '/images/pizzas/o-sole-mio.webp'),
  (9, 'Gazdovská', 'gazdovska', 'Paradajková pizza so šunkou, slaninou, šampiňónmi, cibuľou, bryndzou a cesnakom.', '/images/pizzas/gazdovska.webp'),
  (10, 'Quattro Formaggi', 'quattro-formaggi', 'Mozzarella, parmezán, gorgonzola a ricotta na paradajkovom základe.', '/images/pizzas/quattro-formaggi.webp');

INSERT INTO `pizza_ingredient` (`pizza_id`, `ingredient_id`) VALUES
  (1, 1),
  (1, 3),
  (1, 19),
  (2, 1),
  (2, 3),
  (2, 20),
  (2, 22),
  (2, 14),
  (2, 19),
  (3, 1),
  (3, 3),
  (3, 16),
  (3, 9),
  (3, 19),
  (4, 1),
  (4, 3),
  (4, 13),
  (4, 24),
  (4, 25),
  (4, 7),
  (4, 9),
  (4, 26),
  (4, 19),
  (5, 1),
  (5, 3),
  (5, 5),
  (5, 7),
  (5, 9),
  (5, 22),
  (5, 23),
  (5, 19),
  (6, 1),
  (6, 3),
  (6, 4),
  (6, 12),
  (6, 19),
  (7, 2),
  (7, 3),
  (7, 20),
  (7, 21),
  (7, 19),
  (8, 1),
  (8, 3),
  (8, 4),
  (8, 6),
  (8, 13),
  (8, 27),
  (8, 19),
  (9, 1),
  (9, 3),
  (9, 4),
  (9, 13),
  (9, 5),
  (9, 8),
  (9, 28),
  (9, 29),
  (9, 19),
  (10, 1),
  (10, 3),
  (10, 15),
  (10, 17),
  (10, 18),
  (10, 19);

INSERT INTO `pizza_tag` (`pizza_id`, `tag_id`) VALUES
  (1, 2),
  (1, 5),
  (2, 3),
  (2, 5),
  (3, 1),
  (4, 3),
  (4, 4),
  (5, 2),
  (6, 3),
  (7, 3),
  (8, 3),
  (9, 3),
  (10, 2);

INSERT INTO `pizza_variant` (`id`, `pizza_id`, `pizza_size_id`, `price`) VALUES
  (1, 1, 1, 5.90),
  (2, 1, 2, 7.90),
  (3, 1, 3, 9.90),
  (4, 2, 1, 6.50),
  (5, 2, 2, 8.50),
  (6, 2, 3, 10.90),
  (7, 3, 1, 6.50),
  (8, 3, 2, 8.50),
  (9, 3, 3, 10.90),
  (10, 4, 1, 6.90),
  (11, 4, 2, 8.90),
  (12, 4, 3, 11.50),
  (13, 5, 1, 6.90),
  (14, 5, 2, 8.90),
  (15, 5, 3, 11.50),
  (16, 6, 1, 6.90),
  (17, 6, 2, 8.90),
  (18, 6, 3, 11.50),
  (19, 7, 1, 7.20),
  (20, 7, 2, 9.20),
  (21, 7, 3, 11.90),
  (22, 8, 1, 7.20),
  (23, 8, 2, 9.20),
  (24, 8, 3, 11.90),
  (25, 9, 1, 7.20),
  (26, 9, 2, 9.20),
  (27, 9, 3, 11.90),
  (28, 10, 1, 6.90),
  (29, 10, 2, 8.90),
  (30, 10, 3, 11.50);

INSERT INTO `cart` (`id`, `user_id`) VALUES
  (1, 1),
  (2, 2);

INSERT INTO `cart_item` (`cart_id`, `pizza_variant_id`, `quantity`) VALUES
  (1, 3, 1),
  (1, 11, 2),
  (1, 28, 1);

INSERT INTO `orders` (`id`, `customer_id`, `cook_id`, `courier_id`, `status`, `total_price`, `created_at`, `updated_at`, `customer_name`, `customer_email`, `customer_phone`, `delivery_street`, `delivery_house_number`, `delivery_city`, `delivery_zip_code`, `delivery_note`) VALUES
  (1, 1, NULL, NULL, 'NEW', 16.80, '2026-12-10 11:40:00', '2026-12-10 11:40:00', 'Jana Nováková', 'jana.novakova@example.sk', '+421900111001', 'Štefánikova trieda', '15', 'Nitra', '949 01', NULL),
  (2, 2, 3, NULL, 'IN_PREPARATION', 26.20, '2026-12-10 11:20:00', '2026-12-10 11:25:00', 'Peter Kováč', 'peter.kovac@example.sk', '+421900111002', 'Farská', '3', 'Nitra', '949 01', 'Prosím zazvoniť dvakrát'),
  (3, 1, 4, NULL, 'READY', 20.00, '2026-12-10 10:50:00', '2026-12-10 11:15:00', 'Jana Nováková', 'jana.novakova@example.sk', '+421900111001', 'Mostná', '8', 'Nitra', '949 01', NULL),
  (4, 2, 3, 5, 'OUT_FOR_DELIVERY', 9.20, '2026-12-10 10:10:00', '2026-12-10 10:55:00', 'Peter Kováč', 'peter.kovac@example.sk', '+421900111002', 'Hlavná', '22', 'Nitra', '949 01', NULL),
  (5, 1, 4, 6, 'DELIVERED', 23.00, '2026-12-08 18:30:00', '2026-12-08 19:25:00', 'Jana Nováková', 'jana.novakova@example.sk', '+421900111001', 'Štefánikova trieda', '15', 'Nitra', '949 01', 'Bez olív, prosím'),
  (6, 2, NULL, NULL, 'CANCELLED', 10.90, '2026-12-09 13:00:00', '2026-12-09 13:05:00', 'Peter Kováč', 'peter.kovac@example.sk', '+421900111002', 'Farská', '3', 'Nitra', '949 01', NULL);

INSERT INTO `order_item` (`id`, `pizza_variant_id`, `order_id`, `quantity`, `line_total`, `pizza_name`, `size_name`, `unit_price`) VALUES
  (1, 2, 1, 1, 7.90, 'Margherita', 'Stredná', 7.90),
  (2, 14, 1, 1, 8.90, 'Vegetariana', 'Stredná', 8.90),
  (3, 8, 2, 2, 17.00, 'Di Mare', 'Stredná', 8.50),
  (4, 23, 2, 1, 9.20, 'O Sole Mio', 'Stredná', 9.20),
  (5, 18, 3, 1, 11.50, 'Hawaii', 'Veľká', 11.50),
  (6, 5, 3, 1, 8.50, 'Di Parma', 'Stredná', 8.50),
  (7, 26, 4, 1, 9.20, 'Gazdovská', 'Stredná', 9.20),
  (8, 12, 5, 1, 11.50, 'Mexicana', 'Veľká', 11.50),
  (9, 30, 5, 1, 11.50, 'Quattro Formaggi', 'Veľká', 11.50),
  (10, 9, 6, 1, 10.90, 'Di Mare', 'Veľká', 10.90);
