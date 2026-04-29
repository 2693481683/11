CREATE DATABASE IF NOT EXISTS wedding_photography DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE wedding_photography;

CREATE TABLE IF NOT EXISTS package (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL COMMENT '套餐名称',
    category VARCHAR(50) COMMENT '套餐分类',
    price DECIMAL(10, 2) NOT NULL COMMENT '套餐价格',
    description TEXT COMMENT '套餐描述',
    image_url VARCHAR(255) COMMENT '套餐图片URL',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='婚纱套餐表';

CREATE TABLE IF NOT EXISTS photographer (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL COMMENT '摄影师姓名',
    style VARCHAR(100) NOT NULL COMMENT '擅长风格',
    introduction TEXT COMMENT '简介',
    image_url VARCHAR(255) COMMENT '照片URL',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='摄影师表';

CREATE TABLE IF NOT EXISTS reservation (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL COMMENT '客户姓名',
    phone VARCHAR(20) NOT NULL COMMENT '联系电话',
    package_id INT COMMENT '预约套餐ID',
    shooting_date DATE NOT NULL COMMENT '拍摄日期',
    shooting_time VARCHAR(20) COMMENT '拍摄时间段',
    remark TEXT COMMENT '备注',
    status VARCHAR(20) DEFAULT '待确认' COMMENT '预约状态',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (package_id) REFERENCES package(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预约表';

INSERT INTO package (name, category, price, description, image_url) VALUES
('经典婚纱套餐', '经济实惠', 6888.00, '包含：2套室内服装+2套室外服装，专业化妆造型，30张精修照片，18寸精美相册一本，36寸放大相框一个。', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=wedding%20photography%20classic%20package%20couple%20in%20elegant%20dress%20and%20suit%20professional%20studio&image_size=square_hd'),
('浪漫海景套餐', '外景拍摄', 9888.00, '包含：3套室内服装+3套室外服装，海边外景拍摄，专业化妆造型，50张精修照片，20寸精美相册一本，40寸放大相框一个。', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=romantic%20beach%20wedding%20photography%20couple%20by%20the%20sea%20sunset%20ocean%20view&image_size=square_hd'),
('奢华定制套餐', '高端定制', 15888.00, '包含：4套室内服装+4套室外服装，全程跟拍，顶级化妆师，80张精修照片，24寸豪华相册一本，50寸放大相框一个，婚礼视频剪辑。', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=luxury%20custom%20wedding%20photography%20elegant%20couple%20high%20end%20studio%20chandelier&image_size=square_hd'),
('室内简约套餐', '经济实惠', 5888.00, '包含：3套室内服装，专业化妆造型，25张精修照片，16寸精美相册一本，30寸放大相框一个。', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=indoor%20simple%20wedding%20photography%20studio%20portrait%20elegant%20couple&image_size=square_hd'),
('公园清新套餐', '外景拍摄', 8888.00, '包含：2套室内服装+3套室外服装，城市公园外景拍摄，专业化妆造型，40张精修照片，18寸精美相册一本，36寸放大相框一个。', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=park%20fresh%20wedding%20photography%20couple%20in%20garden%20nature%20greenery&image_size=square_hd'),
('婚礼跟拍套餐', '高端定制', 12888.00, '包含：婚礼当天全程跟拍，从化妆到晚宴，专业双机位摄影，100张精修照片，24寸豪华相册一本，婚礼花絮视频剪辑。', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=wedding%20day%20photography%20ceremony%20bride%20groom%20happy%20moment&image_size=square_hd');

INSERT INTO photographer (name, style, introduction, image_url) VALUES
('张明', '清新自然风', '从事婚纱摄影10年，擅长捕捉新人最自然的瞬间，作品风格清新自然，充满生活气息。', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=professional%20male%20wedding%20photographer%20with%20camera%20smiling%20studio%20portrait&image_size=square_hd'),
('李雪', '浪漫唯美风', '8年摄影经验，专注于浪漫唯美的婚纱摄影，擅长光影构图，作品充满艺术感。', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=professional%20female%20wedding%20photographer%20with%20camera%20creative%20studio%20portrait&image_size=square_hd'),
('王强', '复古经典风', '12年资深摄影师，对复古风格有独特见解，擅长营造怀旧氛围，作品经典耐看。', 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=professional%20male%20photographer%20vintage%20style%20portrait%20with%20old%20camera&image_size=square_hd');
