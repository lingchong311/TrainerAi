create table tr_coach_exercise
(
    id              bigint auto_increment
        primary key,
    coach_id        bigint           not null comment '教练ID',
    exercise_name   varchar(100)     not null comment '动作名称',
    exercise_type   varchar(50)      null comment '动作类型',
    target_muscle   varchar(100)     null comment '目标肌肉',
    description     text             null comment '教学说明',
    video_url       varchar(500)     null comment '教学视频URL',
    image_url       varchar(500)     null comment '示意图URL',
    key_points      text             null comment '要点说明',
    common_mistakes text             null comment '常见错误',
    is_public       char default '0' null comment '是否公开：0-仅自己，1-公开',
    create_time     datetime         null comment '创建时间',
    update_time     datetime         null comment '更新时间'
)
    comment '教练自定义动作教学表';

create table tr_coach_student
(
    id          bigint auto_increment
        primary key,
    coach_id    bigint           not null comment '教练ID',
    student_id  bigint           not null comment '学员ID',
    status      char default '0' null comment '状态：0-正常，1-已解除',
    start_date  datetime         null comment '开始指导日期',
    end_date    datetime         null comment '结束指导日期',
    create_time datetime         null comment '创建时间',
    constraint uk_coach_student
        unique (coach_id, student_id)
)
    comment '教练学员关系表';

create table tr_exercise_library
(
    id               bigint auto_increment
        primary key,
    exercise_name    varchar(100) not null comment '动作名称',
    exercise_type    varchar(50)  null comment '动作类型',
    target_muscle    varchar(100) null comment '目标肌肉',
    difficulty_level char         null comment '难度等级：1-初级，2-中级，3-高级',
    equipment        varchar(200) null comment '所需器材',
    description      text         null comment '动作描述',
    video_url        varchar(500) null comment '教学视频URL',
    image_url        varchar(500) null comment '示意图URL',
    precautions      text         null comment '注意事项',
    create_by        varchar(64)  null comment '创建者',
    create_time      datetime     null comment '创建时间'
)
    comment '动作库表';

create table tr_exercise_record
(
    id                bigint auto_increment
        primary key,
    record_id         bigint        not null comment '训练记录ID',
    item_id           bigint        null comment '训练项目ID',
    exercise_name     varchar(100)  not null comment '动作名称',
    actual_sets       int           null comment '实际完成组数',
    actual_reps       varchar(50)   null comment '实际完成次数',
    actual_weight     decimal(8, 2) null comment '实际使用重量',
    actual_duration   int           null comment '实际用时(分钟)',
    performance_score int           null comment '表现评分(1-10)',
    notes             varchar(500)  null comment '备注'
)
    comment '训练项目执行记录表';

create table tr_student_exercise_access
(
    id                bigint auto_increment
        primary key,
    student_id        bigint   not null comment '学员ID',
    coach_exercise_id bigint   not null comment '教练教学ID',
    coach_id          bigint   not null comment '教练ID',
    grant_time        datetime null comment '授权时间',
    constraint uk_student_exercise
        unique (student_id, coach_exercise_id)
)
    comment '学员教学访问表';

create table tr_training_item
(
    id            bigint auto_increment
        primary key,
    plan_id       bigint        not null comment '训练计划ID',
    exercise_name varchar(100)  not null comment '动作名称',
    exercise_type varchar(50)   null comment '动作类型',
    target_muscle varchar(100)  null comment '目标肌肉',
    sets          int           null comment '计划组数',
    reps          varchar(50)   null comment '计划次数/个数',
    weight        decimal(8, 2) null comment '计划重量(kg)',
    duration      int           null comment '计划时长(分钟)',
    rest_time     int           null comment '休息时间(秒)',
    sort_order    int           null comment '排序',
    notes         varchar(500)  null comment '备注'
)
    comment '训练项目明细表';

create table tr_training_plan
(
    id          bigint auto_increment
        primary key,
    plan_name   varchar(100)     not null comment '计划名称',
    student_id  bigint           not null comment '学员ID',
    coach_id    bigint           null comment '教练ID（如果是教练创建）',
    plan_type   char             null comment '计划类型：1-学员自建，2-教练指定，3-AI生成',
    plan_date   date             null comment '计划执行日期',
    status      char default '0' null comment '状态：0-待执行，1-进行中，2-已完成，3-已取消',
    notes       varchar(500)     null comment '备注',
    create_by   varchar(64)      null comment '创建者',
    create_time datetime         null comment '创建时间',
    update_by   varchar(64)      null comment '更新者',
    update_time datetime         null comment '更新时间'
)
    comment '训练计划表';

create table tr_training_record
(
    id            bigint auto_increment
        primary key,
    plan_id       bigint           not null comment '训练计划ID',
    student_id    bigint           not null comment '学员ID',
    training_date date             not null comment '训练日期',
    start_time    datetime         null comment '开始时间',
    end_time      datetime         null comment '结束时间',
    duration      int              null comment '总时长(分钟)',
    status        char default '0' null comment '状态：0-进行中，1-已完成，2-中断',
    feeling       varchar(200)     null comment '训练感受',
    energy_level  int              null comment '精力水平(1-5)',
    create_time   datetime         null comment '创建时间'
)
    comment '训练记录表';

create table tr_training_stats
(
    id             bigint auto_increment
        primary key,
    user_id        bigint         not null comment '用户ID',
    user_type      char           null comment '用户类型',
    stats_type     char           null comment '统计类型：1-日，2-周，3-月',
    stats_date     date           null comment '统计日期',
    total_duration int            null comment '总训练时长(分钟)',
    total_volume   decimal(12, 2) null comment '总训练容量(重量*次数*组数)',
    total_calories int            null comment '总消耗卡路里',
    train_days     int            null comment '训练天数',
    avg_intensity  decimal(3, 1)  null comment '平均强度',
    create_time    datetime       null comment '创建时间',
    update_time    datetime       null comment '更新时间'
)
    comment '训练统计表';

create index idx_user_stats
    on tr_training_stats (user_id, stats_type, stats_date);

create table tr_user_profile
(
    user_id          bigint        not null comment '用户ID，关联sys_user'
        primary key,
    user_type        char          null comment '用户类型：1-学员，2-教练',
    nickname         varchar(50)   null comment '昵称',
    avatar           varchar(255)  null comment '头像',
    gender           char          null comment '性别',
    birth_date       date          null comment '出生日期',
    height           decimal(5, 2) null comment '身高(cm)',
    weight           decimal(5, 2) null comment '体重(kg)',
    experience_years int           null comment '训练年限'
)
    comment '用户扩展信息表';
create table tr_user_profile
(
    user_id          bigint        not null comment '用户ID，关联sys_user'
        primary key,
    user_type        char          null comment '用户类型：1-学员，2-教练',
    nickname         varchar(50)   null comment '昵称',
    avatar           varchar(255)  null comment '头像',
    gender           char          null comment '性别',
    birth_date       date          null comment '出生日期',
    height           decimal(5, 2) null comment '身高(cm)',
    weight           decimal(5, 2) null comment '体重(kg)',
    experience_years int           null comment '训练年限'
)
    comment '用户扩展信息表';


