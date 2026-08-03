create table admin
(
    worker_id bigint       not null comment '用户id雪花算法生成'
        primary key,
    user_name varchar(20)  not null comment '用户名',
    password  varchar(100) not null comment '用户密码',
    role      int          not null comment '用户类型 1 管理员 2 班主任 3 老师 4 学生',
    constraint admin_pk
        unique (user_name)
)
    comment '用户表' engine = InnoDB;

create table grade
(
    grade_no   int auto_increment comment '年级编号'
        primary key,
    grade_name varchar(20) not null comment '年纪名称',
    detail     varchar(20) not null comment '描述'
)
    engine = InnoDB;

create table teacher
(
    teacher_no   int auto_increment comment '教师编号'
        primary key,
    teacher_name varchar(30) not null comment '教师名称',
    teacher_sex  int         not null comment '教师性别 0：男，1：女',
    teacher_age  int         null comment '教师年龄',
    role         int         not null comment '1语文 2数学 3英语 4生物 5化学 6地理 7体育 8历史 9政治 ',
    teache_role  int         not null comment '1班主任 2普通教师'
)
    engine = InnoDB;

create table classes
(
    classes_no   int auto_increment comment '班级编号'
        primary key,
    classes_name varchar(20)    null comment '班级名称 只分两个班',
    classes_max  int default 40 null comment '班级最大人数40人',
    teacher_no   int            null comment '老师编号',
    grade_no     int            null comment '年级编号',
    teacher_role int            not null comment '1班主任 2普通教师',
    role         int            not null comment '该老师教学的是什么科目',
    constraint classes_grade_grade_no_fk
        foreign key (grade_no) references grade (grade_no),
    constraint classes_techer_techer_no_fk
        foreign key (teacher_no) references teacher (teacher_no)
)
    engine = InnoDB;

create table student
(
    stu_no    int auto_increment comment '学生编号'
        primary key,
    stu_name  varchar(20) not null comment '学生姓名',
    stu_sex   int         not null comment '学生性别 0：男，1：女',
    stu_age   int         null comment '学生年龄',
    stu_grade int         null comment '学生年级',
    stu_class int         null comment '学生班级',
    constraint student_classes_classes_no_fk
        foreign key (stu_class) references classes (classes_no),
    constraint student_grade_grade_no_fk
        foreign key (stu_grade) references grade (grade_no)
)
    comment '学生表' engine = InnoDB;

