--
-- PostgreSQL database dump
--

\restrict mEP3INUvPAfSrsyt2hVo3G6D3Mw9lsOKsSexgy0lxa2snE9f8fZroEjZQ3SINQ6

-- Dumped from database version 18.6
-- Dumped by pg_dump version 18.6

-- Started on 2026-12-07 16:24:30

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 220 (class 1259 OID 32914)
-- Name: ORDER; Type: TABLE; Schema: public; Owner: talabat
--

CREATE TABLE public."ORDER" (
    order_id integer NOT NULL,
    date_delivered date,
    instructions text,
    number_of_items integer,
    ordered_at timestamp(6) without time zone NOT NULL,
    payment_method character varying(50) NOT NULL,
    service_fee numeric(8,2) NOT NULL,
    status character varying(50),
    sub_total numeric(10,2) NOT NULL,
    time_delivered time(6) without time zone,
    total_amount numeric(10,2) NOT NULL,
    branch_id bigint NOT NULL,
    rider_id bigint,
    user_id bigint NOT NULL
);


ALTER TABLE public."ORDER" OWNER TO talabat;

--
-- TOC entry 219 (class 1259 OID 32913)
-- Name: ORDER_order_id_seq; Type: SEQUENCE; Schema: public; Owner: talabat
--

CREATE SEQUENCE public."ORDER_order_id_seq"
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public."ORDER_order_id_seq" OWNER TO talabat;

--
-- TOC entry 5139 (class 0 OID 0)
-- Dependencies: 219
-- Name: ORDER_order_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: talabat
--

ALTER SEQUENCE public."ORDER_order_id_seq" OWNED BY public."ORDER".order_id;


--
-- TOC entry 221 (class 1259 OID 32930)
-- Name: bike; Type: TABLE; Schema: public; Owner: talabat
--

CREATE TABLE public.bike (
    vehicle_id integer NOT NULL,
    rider_id bigint NOT NULL
);


ALTER TABLE public.bike OWNER TO talabat;

--
-- TOC entry 223 (class 1259 OID 32938)
-- Name: branch; Type: TABLE; Schema: public; Owner: talabat
--

CREATE TABLE public.branch (
    branch_id bigint NOT NULL,
    building_number character varying(50),
    city character varying(50) NOT NULL,
    delivery_fee numeric(38,2) NOT NULL,
    delivery_time integer,
    end_hour time(6) without time zone,
    phone_number character varying(11) NOT NULL,
    start_hour time(6) without time zone,
    street character varying(50) NOT NULL,
    store_id bigint NOT NULL
);


ALTER TABLE public.branch OWNER TO talabat;

--
-- TOC entry 222 (class 1259 OID 32937)
-- Name: branch_branch_id_seq; Type: SEQUENCE; Schema: public; Owner: talabat
--

CREATE SEQUENCE public.branch_branch_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.branch_branch_id_seq OWNER TO talabat;

--
-- TOC entry 5140 (class 0 OID 0)
-- Dependencies: 222
-- Name: branch_branch_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: talabat
--

ALTER SEQUENCE public.branch_branch_id_seq OWNED BY public.branch.branch_id;


--
-- TOC entry 224 (class 1259 OID 32950)
-- Name: contains; Type: TABLE; Schema: public; Owner: talabat
--

CREATE TABLE public.contains (
    add_on character varying(100),
    note character varying(100),
    ordered_quantity integer NOT NULL,
    item_id bigint NOT NULL,
    order_id bigint NOT NULL
);


ALTER TABLE public.contains OWNER TO talabat;

--
-- TOC entry 226 (class 1259 OID 32959)
-- Name: item; Type: TABLE; Schema: public; Owner: talabat
--

CREATE TABLE public.item (
    item_type character varying(31) NOT NULL,
    item_id bigint NOT NULL,
    description character varying(255),
    name character varying(100) NOT NULL
);


ALTER TABLE public.item OWNER TO talabat;

--
-- TOC entry 225 (class 1259 OID 32958)
-- Name: item_item_id_seq; Type: SEQUENCE; Schema: public; Owner: talabat
--

CREATE SEQUENCE public.item_item_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.item_item_id_seq OWNER TO talabat;

--
-- TOC entry 5141 (class 0 OID 0)
-- Dependencies: 225
-- Name: item_item_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: talabat
--

ALTER SEQUENCE public.item_item_id_seq OWNED BY public.item.item_id;


--
-- TOC entry 227 (class 1259 OID 32968)
-- Name: motorcycle; Type: TABLE; Schema: public; Owner: talabat
--

CREATE TABLE public.motorcycle (
    vehicle_id integer NOT NULL,
    driving_license character varying(50) NOT NULL,
    motorcycle_license character varying(50) NOT NULL,
    motorcycle_plate character varying(50) NOT NULL,
    rider_id bigint NOT NULL
);


ALTER TABLE public.motorcycle OWNER TO talabat;

--
-- TOC entry 228 (class 1259 OID 32978)
-- Name: prepareditem; Type: TABLE; Schema: public; Owner: talabat
--

CREATE TABLE public.prepareditem (
    item_id bigint NOT NULL
);


ALTER TABLE public.prepareditem OWNER TO talabat;

--
-- TOC entry 229 (class 1259 OID 32984)
-- Name: product; Type: TABLE; Schema: public; Owner: talabat
--

CREATE TABLE public.product (
    item_id bigint NOT NULL
);


ALTER TABLE public.product OWNER TO talabat;

--
-- TOC entry 230 (class 1259 OID 32990)
-- Name: rider_address; Type: TABLE; Schema: public; Owner: talabat
--

CREATE TABLE public.rider_address (
    building_number integer NOT NULL,
    city character varying(40) NOT NULL,
    street character varying(100) NOT NULL,
    rider_id bigint NOT NULL
);


ALTER TABLE public.rider_address OWNER TO talabat;

--
-- TOC entry 232 (class 1259 OID 33000)
-- Name: riders; Type: TABLE; Schema: public; Owner: talabat
--

CREATE TABLE public.riders (
    rider_id bigint NOT NULL,
    date_of_birth date,
    first_name character varying(50) NOT NULL,
    gender character varying(20),
    last_name character varying(50) NOT NULL,
    middle_name character varying(50) NOT NULL,
    national_id character varying(20) NOT NULL,
    phone_number character varying(11) NOT NULL
);


ALTER TABLE public.riders OWNER TO talabat;

--
-- TOC entry 231 (class 1259 OID 32999)
-- Name: riders_rider_id_seq; Type: SEQUENCE; Schema: public; Owner: talabat
--

CREATE SEQUENCE public.riders_rider_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.riders_rider_id_seq OWNER TO talabat;

--
-- TOC entry 5142 (class 0 OID 0)
-- Dependencies: 231
-- Name: riders_rider_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: talabat
--

ALTER SEQUENCE public.riders_rider_id_seq OWNED BY public.riders.rider_id;


--
-- TOC entry 233 (class 1259 OID 33012)
-- Name: sells; Type: TABLE; Schema: public; Owner: talabat
--

CREATE TABLE public.sells (
    price numeric(10,2) NOT NULL,
    item_id bigint NOT NULL,
    store_id bigint NOT NULL
);


ALTER TABLE public.sells OWNER TO talabat;

--
-- TOC entry 234 (class 1259 OID 33020)
-- Name: stock; Type: TABLE; Schema: public; Owner: talabat
--

CREATE TABLE public.stock (
    quantityinstock integer NOT NULL,
    status character varying(30),
    branch_id bigint NOT NULL,
    product_id bigint NOT NULL
);


ALTER TABLE public.stock OWNER TO talabat;

--
-- TOC entry 236 (class 1259 OID 33029)
-- Name: store; Type: TABLE; Schema: public; Owner: talabat
--

CREATE TABLE public.store (
    store_id bigint NOT NULL,
    min_order_price numeric(38,2),
    name character varying(100) NOT NULL,
    service_rate numeric(38,2) NOT NULL,
    description character varying(255)
);


ALTER TABLE public.store OWNER TO talabat;

--
-- TOC entry 235 (class 1259 OID 33028)
-- Name: store_store_id_seq; Type: SEQUENCE; Schema: public; Owner: talabat
--

CREATE SEQUENCE public.store_store_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.store_store_id_seq OWNER TO talabat;

--
-- TOC entry 5143 (class 0 OID 0)
-- Dependencies: 235
-- Name: store_store_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: talabat
--

ALTER SEQUENCE public.store_store_id_seq OWNED BY public.store.store_id;


--
-- TOC entry 237 (class 1259 OID 33038)
-- Name: user_address; Type: TABLE; Schema: public; Owner: talabat
--

CREATE TABLE public.user_address (
    apartment_number integer NOT NULL,
    building_number character varying(100) NOT NULL,
    city character varying(40) NOT NULL,
    street character varying(100) NOT NULL,
    user_id bigint NOT NULL
);


ALTER TABLE public.user_address OWNER TO talabat;

--
-- TOC entry 239 (class 1259 OID 33049)
-- Name: users; Type: TABLE; Schema: public; Owner: talabat
--

CREATE TABLE public.users (
    user_id bigint NOT NULL,
    date_of_birth date,
    email character varying(100) NOT NULL,
    first_name character varying(60) NOT NULL,
    gender character varying(10),
    last_name character varying(60) NOT NULL,
    phone_number character varying(11) NOT NULL,
    points double precision,
    preferred_payment_method character varying(60)
);


ALTER TABLE public.users OWNER TO talabat;

--
-- TOC entry 238 (class 1259 OID 33048)
-- Name: users_user_id_seq; Type: SEQUENCE; Schema: public; Owner: talabat
--

CREATE SEQUENCE public.users_user_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.users_user_id_seq OWNER TO talabat;

--
-- TOC entry 5144 (class 0 OID 0)
-- Dependencies: 238
-- Name: users_user_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: talabat
--

ALTER SEQUENCE public.users_user_id_seq OWNED BY public.users.user_id;


--
-- TOC entry 240 (class 1259 OID 33070)
-- Name: vehicle_seq; Type: SEQUENCE; Schema: public; Owner: talabat
--

CREATE SEQUENCE public.vehicle_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.vehicle_seq OWNER TO talabat;

--
-- TOC entry 4918 (class 2604 OID 32917)
-- Name: ORDER order_id; Type: DEFAULT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public."ORDER" ALTER COLUMN order_id SET DEFAULT nextval('public."ORDER_order_id_seq"'::regclass);


--
-- TOC entry 4919 (class 2604 OID 32941)
-- Name: branch branch_id; Type: DEFAULT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.branch ALTER COLUMN branch_id SET DEFAULT nextval('public.branch_branch_id_seq'::regclass);


--
-- TOC entry 4920 (class 2604 OID 32962)
-- Name: item item_id; Type: DEFAULT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.item ALTER COLUMN item_id SET DEFAULT nextval('public.item_item_id_seq'::regclass);


--
-- TOC entry 4921 (class 2604 OID 33003)
-- Name: riders rider_id; Type: DEFAULT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.riders ALTER COLUMN rider_id SET DEFAULT nextval('public.riders_rider_id_seq'::regclass);


--
-- TOC entry 4922 (class 2604 OID 33032)
-- Name: store store_id; Type: DEFAULT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.store ALTER COLUMN store_id SET DEFAULT nextval('public.store_store_id_seq'::regclass);


--
-- TOC entry 4923 (class 2604 OID 33052)
-- Name: users user_id; Type: DEFAULT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.users ALTER COLUMN user_id SET DEFAULT nextval('public.users_user_id_seq'::regclass);


--
-- TOC entry 4925 (class 2606 OID 32929)
-- Name: ORDER ORDER_pkey; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public."ORDER"
    ADD CONSTRAINT "ORDER_pkey" PRIMARY KEY (order_id);


--
-- TOC entry 4930 (class 2606 OID 32936)
-- Name: bike bike_pkey; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.bike
    ADD CONSTRAINT bike_pkey PRIMARY KEY (vehicle_id);


--
-- TOC entry 4932 (class 2606 OID 32949)
-- Name: branch branch_pkey; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.branch
    ADD CONSTRAINT branch_pkey PRIMARY KEY (branch_id);


--
-- TOC entry 4936 (class 2606 OID 32957)
-- Name: contains contains_pkey; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.contains
    ADD CONSTRAINT contains_pkey PRIMARY KEY (item_id, order_id);


--
-- TOC entry 4938 (class 2606 OID 32967)
-- Name: item item_pkey; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.item
    ADD CONSTRAINT item_pkey PRIMARY KEY (item_id);


--
-- TOC entry 4940 (class 2606 OID 32977)
-- Name: motorcycle motorcycle_pkey; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.motorcycle
    ADD CONSTRAINT motorcycle_pkey PRIMARY KEY (vehicle_id);


--
-- TOC entry 4946 (class 2606 OID 32983)
-- Name: prepareditem prepareditem_pkey; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.prepareditem
    ADD CONSTRAINT prepareditem_pkey PRIMARY KEY (item_id);


--
-- TOC entry 4948 (class 2606 OID 32989)
-- Name: product product_pkey; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.product
    ADD CONSTRAINT product_pkey PRIMARY KEY (item_id);


--
-- TOC entry 4950 (class 2606 OID 32998)
-- Name: rider_address rider_address_pkey; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.rider_address
    ADD CONSTRAINT rider_address_pkey PRIMARY KEY (building_number, city, street, rider_id);


--
-- TOC entry 4952 (class 2606 OID 33011)
-- Name: riders riders_pkey; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.riders
    ADD CONSTRAINT riders_pkey PRIMARY KEY (rider_id);


--
-- TOC entry 4958 (class 2606 OID 33019)
-- Name: sells sells_pkey; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.sells
    ADD CONSTRAINT sells_pkey PRIMARY KEY (item_id, store_id);


--
-- TOC entry 4960 (class 2606 OID 33027)
-- Name: stock stock_pkey; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.stock
    ADD CONSTRAINT stock_pkey PRIMARY KEY (branch_id, product_id);


--
-- TOC entry 4962 (class 2606 OID 33037)
-- Name: store store_pkey; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.store
    ADD CONSTRAINT store_pkey PRIMARY KEY (store_id);


--
-- TOC entry 4954 (class 2606 OID 33065)
-- Name: riders uk_eqjk95frqv58qcwjfn5x9usmi; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.riders
    ADD CONSTRAINT uk_eqjk95frqv58qcwjfn5x9usmi UNIQUE (national_id);


--
-- TOC entry 4956 (class 2606 OID 33067)
-- Name: riders uk_h4cp4glb9cygh4yp3s936c4h4; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.riders
    ADD CONSTRAINT uk_h4cp4glb9cygh4yp3s936c4h4 UNIQUE (phone_number);


--
-- TOC entry 4942 (class 2606 OID 33061)
-- Name: motorcycle uk_lqf05tapi21oajg15t67m6qud; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.motorcycle
    ADD CONSTRAINT uk_lqf05tapi21oajg15t67m6qud UNIQUE (motorcycle_license);


--
-- TOC entry 4944 (class 2606 OID 33063)
-- Name: motorcycle uk_ls93pctuuuddtnbtv7ejh2v1w; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.motorcycle
    ADD CONSTRAINT uk_ls93pctuuuddtnbtv7ejh2v1w UNIQUE (motorcycle_plate);


--
-- TOC entry 4967 (class 2606 OID 33069)
-- Name: users uk_p29tk419agt4puhcttbrv0ge7; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.users
    ADD CONSTRAINT uk_p29tk419agt4puhcttbrv0ge7 UNIQUE (email);


--
-- TOC entry 4965 (class 2606 OID 33047)
-- Name: user_address user_address_pkey; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.user_address
    ADD CONSTRAINT user_address_pkey PRIMARY KEY (apartment_number, building_number, city, street, user_id);


--
-- TOC entry 4969 (class 2606 OID 33059)
-- Name: users users_pkey; Type: CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.users
    ADD CONSTRAINT users_pkey PRIMARY KEY (user_id);


--
-- TOC entry 4933 (class 1259 OID 33155)
-- Name: idx_branch_city; Type: INDEX; Schema: public; Owner: talabat
--

CREATE INDEX idx_branch_city ON public.branch USING btree (city);


--
-- TOC entry 4934 (class 1259 OID 33154)
-- Name: idx_branch_store_id; Type: INDEX; Schema: public; Owner: talabat
--

CREATE INDEX idx_branch_store_id ON public.branch USING btree (store_id);


--
-- TOC entry 4926 (class 1259 OID 33157)
-- Name: idx_order_rider_id; Type: INDEX; Schema: public; Owner: talabat
--

CREATE INDEX idx_order_rider_id ON public."ORDER" USING btree (rider_id);


--
-- TOC entry 4927 (class 1259 OID 33156)
-- Name: idx_order_total_amount; Type: INDEX; Schema: public; Owner: talabat
--

CREATE INDEX idx_order_total_amount ON public."ORDER" USING btree (total_amount);


--
-- TOC entry 4928 (class 1259 OID 33158)
-- Name: idx_orders_user_id; Type: INDEX; Schema: public; Owner: talabat
--

CREATE INDEX idx_orders_user_id ON public."ORDER" USING btree (user_id);


--
-- TOC entry 4963 (class 1259 OID 33153)
-- Name: idx_users_city; Type: INDEX; Schema: public; Owner: talabat
--

CREATE INDEX idx_users_city ON public.user_address USING btree (city);


--
-- TOC entry 4970 (class 2606 OID 33071)
-- Name: ORDER fk4jyqdqq7rg87cnvpxhn68aely; Type: FK CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public."ORDER"
    ADD CONSTRAINT fk4jyqdqq7rg87cnvpxhn68aely FOREIGN KEY (branch_id) REFERENCES public.branch(branch_id);


--
-- TOC entry 4978 (class 2606 OID 33111)
-- Name: prepareditem fk6t7j9cqdf91e70f95oec57w86; Type: FK CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.prepareditem
    ADD CONSTRAINT fk6t7j9cqdf91e70f95oec57w86 FOREIGN KEY (item_id) REFERENCES public.item(item_id);


--
-- TOC entry 4973 (class 2606 OID 33086)
-- Name: bike fk8miha5e0n8s4othjmvwr6f3ay; Type: FK CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.bike
    ADD CONSTRAINT fk8miha5e0n8s4othjmvwr6f3ay FOREIGN KEY (rider_id) REFERENCES public.riders(rider_id);


--
-- TOC entry 4971 (class 2606 OID 33076)
-- Name: ORDER fkbts518iqvp5d56tixhyeathr1; Type: FK CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public."ORDER"
    ADD CONSTRAINT fkbts518iqvp5d56tixhyeathr1 FOREIGN KEY (rider_id) REFERENCES public.riders(rider_id);


--
-- TOC entry 4979 (class 2606 OID 33116)
-- Name: product fkdgsv5s71eeuw6xbrv4o8lolh5; Type: FK CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.product
    ADD CONSTRAINT fkdgsv5s71eeuw6xbrv4o8lolh5 FOREIGN KEY (item_id) REFERENCES public.item(item_id);


--
-- TOC entry 4975 (class 2606 OID 33101)
-- Name: contains fkdwvkxg9wqn2rdhnhanquykr3t; Type: FK CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.contains
    ADD CONSTRAINT fkdwvkxg9wqn2rdhnhanquykr3t FOREIGN KEY (order_id) REFERENCES public."ORDER"(order_id);


--
-- TOC entry 4977 (class 2606 OID 33106)
-- Name: motorcycle fkek2sk04ogg40a1swqp3djxicq; Type: FK CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.motorcycle
    ADD CONSTRAINT fkek2sk04ogg40a1swqp3djxicq FOREIGN KEY (rider_id) REFERENCES public.riders(rider_id);


--
-- TOC entry 4983 (class 2606 OID 33141)
-- Name: stock fkfv9i736ynnxhhx73v33j0s0lx; Type: FK CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.stock
    ADD CONSTRAINT fkfv9i736ynnxhhx73v33j0s0lx FOREIGN KEY (product_id) REFERENCES public.product(item_id);


--
-- TOC entry 4981 (class 2606 OID 33131)
-- Name: sells fkiipih6ytl42n171o6k7ph5vw6; Type: FK CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.sells
    ADD CONSTRAINT fkiipih6ytl42n171o6k7ph5vw6 FOREIGN KEY (store_id) REFERENCES public.store(store_id);


--
-- TOC entry 4976 (class 2606 OID 33096)
-- Name: contains fkik42smspdypxelqx4fgr9ov9g; Type: FK CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.contains
    ADD CONSTRAINT fkik42smspdypxelqx4fgr9ov9g FOREIGN KEY (item_id) REFERENCES public.item(item_id);


--
-- TOC entry 4972 (class 2606 OID 33081)
-- Name: ORDER fkjf3pw04hic09v59wcwviodv4e; Type: FK CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public."ORDER"
    ADD CONSTRAINT fkjf3pw04hic09v59wcwviodv4e FOREIGN KEY (user_id) REFERENCES public.users(user_id);


--
-- TOC entry 4974 (class 2606 OID 33091)
-- Name: branch fkkdqilw6fhfjl7nm59xlfbaqru; Type: FK CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.branch
    ADD CONSTRAINT fkkdqilw6fhfjl7nm59xlfbaqru FOREIGN KEY (store_id) REFERENCES public.store(store_id);


--
-- TOC entry 4980 (class 2606 OID 33121)
-- Name: rider_address fkmllujyn2m49uoxvfl93i474r5; Type: FK CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.rider_address
    ADD CONSTRAINT fkmllujyn2m49uoxvfl93i474r5 FOREIGN KEY (rider_id) REFERENCES public.riders(rider_id);


--
-- TOC entry 4982 (class 2606 OID 33126)
-- Name: sells fkpjqb8ejr7k172k1d7saslol7h; Type: FK CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.sells
    ADD CONSTRAINT fkpjqb8ejr7k172k1d7saslol7h FOREIGN KEY (item_id) REFERENCES public.item(item_id);


--
-- TOC entry 4985 (class 2606 OID 33146)
-- Name: user_address fkqy9nbq3cc430rnpyaonsdxf7k; Type: FK CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.user_address
    ADD CONSTRAINT fkqy9nbq3cc430rnpyaonsdxf7k FOREIGN KEY (user_id) REFERENCES public.users(user_id);


--
-- TOC entry 4984 (class 2606 OID 33136)
-- Name: stock fkyofl3a2qtgtqt13nl4lcgvfe; Type: FK CONSTRAINT; Schema: public; Owner: talabat
--

ALTER TABLE ONLY public.stock
    ADD CONSTRAINT fkyofl3a2qtgtqt13nl4lcgvfe FOREIGN KEY (branch_id) REFERENCES public.branch(branch_id);


--
-- TOC entry 5138 (class 0 OID 0)
-- Dependencies: 5
-- Name: SCHEMA public; Type: ACL; Schema: -; Owner: pg_database_owner
--

GRANT ALL ON SCHEMA public TO talabat;


-- Completed on 2026-12-07 16:24:30

--
-- PostgreSQL database dump complete
--

\unrestrict mEP3INUvPAfSrsyt2hVo3G6D3Mw9lsOKsSexgy0lxa2snE9f8fZroEjZQ3SINQ6

