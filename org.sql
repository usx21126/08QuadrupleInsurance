/*==============================================================*/
/* DBMS name:      MySQL 5.0                                    */
/* Created on:     2025/10/2 17:39:07                           */
/*==============================================================*/


drop table if exists tb_dept;

drop table if exists tb_org;

drop table if exists tb_pril;

drop table if exists tb_role;

drop table if exists tb_user;

drop table if exists tb_user_role;

drop table if exists 角色权限;

/*==============================================================*/
/* Table: tb_dept                                               */
/*==============================================================*/
create table tb_dept
(
   dept_id              bigint not null,
   org_id               bigint comment '机构ID',
   dept_name            varchar(20) not null,
   status               smallint,
   primary key (dept_id)
);

/*==============================================================*/
/* Table: tb_org                                                */
/*==============================================================*/
create table tb_org
(
   org_id               bigint not null auto_increment comment '机构ID',
   org_name             varchar(20) comment '机构名',
   org_status           smallint default 1 comment '状态',
   primary key (org_id)
);

/*==============================================================*/
/* Table: tb_pril                                               */
/*==============================================================*/
create table tb_pril
(
   权限ID                 bigint not null,
   权限名称                 varchar(20),
   状态                   smallint,
   primary key (权限ID)
);

/*==============================================================*/
/* Table: tb_role                                               */
/*==============================================================*/
create table tb_role
(
   role_id              varchar(32) not null,
   role_name            varchar(20),
   status               smallint,
   primary key (role_id)
);

/*==============================================================*/
/* Table: tb_user                                               */
/*==============================================================*/
create table tb_user
(
   user_id              bigint not null,
   dept_id              bigint,
   user_name            varchar(20) not null,
   user_status          smallint,
   primary key (user_id)
);

/*==============================================================*/
/* Table: tb_user_role                                          */
/*==============================================================*/
create table tb_user_role
(
   role_id              varchar(32) not null,
   user_id              bigint not null,
   status               smallint,
   primary key (role_id, user_id)
);

/*==============================================================*/
/* Table: 角色权限                                                  */
/*==============================================================*/
create table 角色权限
(
   权限ID                 bigint not null,
   role_id              varchar(32) not null,
   primary key (权限ID, role_id)
);

alter table tb_dept add constraint FK_机构部门关系 foreign key (org_id)
      references tb_org (org_id) on delete restrict on update restrict;

alter table tb_user add constraint FK_Relationship_2 foreign key (dept_id)
      references tb_dept (dept_id) on delete restrict on update restrict;

alter table tb_user_role add constraint FK_tb_user_role foreign key (role_id)
      references tb_role (role_id) on delete restrict on update restrict;

alter table tb_user_role add constraint FK_tb_user_role foreign key (user_id)
      references tb_user (user_id) on delete restrict on update restrict;

alter table 角色权限 add constraint FK_belong foreign key (role_id)
      references tb_role (role_id) on delete restrict on update restrict;

alter table 角色权限 add constraint FK_have foreign key (权限ID)
      references tb_pril (权限ID) on delete restrict on update restrict;

