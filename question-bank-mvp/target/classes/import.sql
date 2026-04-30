INSERT INTO knowledge_point(id, name, code, parent_id, description) VALUES (1, '代数', 'math-algebra', NULL, '初中代数基础');
INSERT INTO knowledge_point(id, name, code, parent_id, description) VALUES (2, '一次函数', 'math-linear-function', 1, '一次函数基础');
INSERT INTO knowledge_point(id, name, code, parent_id, description) VALUES (3, '方程', 'math-equation', 1, '方程基础');

INSERT INTO question(id, title, content, type, difficulty, score, answer, analysis, status) VALUES
(1, '一次函数基础题1', '已知 y = 2x + 1，求 x=2 时 y 的值。', 'SINGLE_CHOICE', 'EASY', 5, '5', '代入 x=2 得 y=5。', 'PUBLISHED');
INSERT INTO question(id, title, content, type, difficulty, score, answer, analysis, status) VALUES
(2, '一次函数基础题2', '下列图像中哪一个表示一次函数。', 'SINGLE_CHOICE', 'EASY', 5, 'A', '根据函数图像定义判断。', 'PUBLISHED');
INSERT INTO question(id, title, content, type, difficulty, score, answer, analysis, status) VALUES
(3, '方程计算题', '解方程 2x + 3 = 7。', 'SHORT_ANSWER', 'MEDIUM', 10, '2', '移项后求解。', 'PUBLISHED');
INSERT INTO question(id, title, content, type, difficulty, score, answer, analysis, status) VALUES
(4, '草稿题示例', '这是一道未发布的题目。', 'SINGLE_CHOICE', 'EASY', 5, 'B', '演示草稿状态。', 'DRAFT');

INSERT INTO question_knowledge_point(id, question_id, knowledge_point_id) VALUES (1, 1, 2);
INSERT INTO question_knowledge_point(id, question_id, knowledge_point_id) VALUES (2, 2, 2);
INSERT INTO question_knowledge_point(id, question_id, knowledge_point_id) VALUES (3, 3, 3);
