-- # Write your MySQL query statement below
-- select p.product_id, IFNULL(ROUND(SUM(units*price)/SUM(units),2),0) AS average_price, p.price, u.units from Prices as p , UnitsSold as u where (u.purchase_date >= p.start_date and u.purchase_date <= p.end_date) and (p.product_id = u.product_id);

select p.product_id, IFNULL(ROUND(SUM(UNITS * PRICE)/SUM(UNITS), 2), 0) AS average_price from Prices as p left join UnitsSold as u on p.product_id = u.product_id and u.purchase_date BETWEEN start_date AND end_date group by product_id; 