-- 코드를 입력하세요
SELECT u.USER_ID, u.NICKNAME, SUM(b.price) as TOTAL_SALES
from USED_GOODS_BOARD as b
join USED_GOODS_USER as u on b.WRITER_ID = u.USER_ID
where b.STATUS = 'DONE'
group by u.USER_ID
having SUM(b.price) >= 700000
order by TOTAL_SALES asc;