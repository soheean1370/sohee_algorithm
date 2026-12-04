-- 코드를 입력하세요
SELECT p.PRODUCT_ID, p.PRODUCT_NAME, SUM(p.PRICE * o.AMOUNT) as TOTAL_SALES
from FOOD_PRODUCT as p
join FOOD_ORDER as o on p.PRODUCT_ID = o.PRODUCT_ID
where o.PRODUCE_DATE like '2022-05%'
group by p.PRODUCT_ID
order by SUM(p.PRICE * o.AMOUNT) desc, p.PRODUCT_ID asc;
