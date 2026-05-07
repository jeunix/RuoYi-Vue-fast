# 学生分数查询功能安装说明

## 1. 数据库配置
首先执行 SQL 脚本创建数据表：
```bash
mysql -u 用户名 -p 密码 数据库名 < /workspace/sql/student_score.sql
```

或者在 MySQL 客户端中直接执行 `sql/student_score.sql` 文件中的 SQL 语句。

## 2. 后端代码说明
已生成完整的后端代码，位于以下目录：

### 目录结构
```
src/main/java/com/ruoyi/project/student/score/
├── controller/           # 控制器层
│   └── SysStudentScoreController.java
├── domain/              # 实体类
│   └── SysStudentScore.java
├── mapper/              # Mapper 接口
│   └── SysStudentScoreMapper.java
├── service/             # Service 接口
│   ├── ISysStudentScoreService.java
│   └── impl/
│       └── SysStudentScoreServiceImpl.java
```

### Mapper XML 文件
```
src/main/resources/mapper/student/score/SysStudentScoreMapper.xml
```

## 3. 前端代码（需要手动创建）
由于当前项目只包含后端代码，前端代码需要在 Vue 项目中创建。

### 3.1 API 文件
在 `ruoyi-ui/src/api/student/` 目录下创建 `score.js`：

```javascript
import request from '@/utils/request'

// 查询学生分数列表
export function listScore(query) {
  return request({
    url: '/student/score/list',
    method: 'get',
    params: query
  })
}

// 查询学生分数详细
export function getScore(scoreId) {
  return request({
    url: '/student/score/' + scoreId,
    method: 'get'
  })
}

// 新增学生分数
export function addScore(data) {
  return request({
    url: '/student/score',
    method: 'post',
    data: data
  })
}

// 修改学生分数
export function updateScore(data) {
  return request({
    url: '/student/score',
    method: 'put',
    data: data
  })
}

// 删除学生分数
export function delScore(scoreId) {
  return request({
    url: '/student/score/' + scoreId,
    method: 'delete'
  })
}

// 导出学生分数
export function exportScore(query) {
  return request({
    url: '/student/score/export',
    method: 'post',
    data: query
  })
}
```

### 3.2 视图文件
在 `ruoyi-ui/src/views/student/score/` 目录下创建 `index.vue`（可使用若依代码生成器生成或参考其他模块编写）。

## 4. 菜单权限配置
启动项目后，登录系统管理员账号，进行以下配置：

### 4.1 添加菜单
进入【系统管理】→【菜单管理】，点击"新增"，添加以下菜单：

**主菜单：**
- 菜单名称：学生管理
- 菜单类型：目录
- 路由地址：student
- 图标：education

**子菜单：**
- 菜单名称：分数查询
- 菜单类型：菜单
- 父菜单：学生管理
- 路由地址：score
- 组件路径：student/score/index
- 权限标识：student:score:list

### 4.2 添加按钮权限
在"分数查询"菜单下添加以下按钮：
- 新增（权限标识：student:score:add）
- 修改（权限标识：student:score:edit）
- 删除（权限标识：student:score:remove）
- 导出（权限标识：student:score:export）
- 查询（权限标识：student:score:query）

### 4.3 分配角色权限
进入【系统管理】→【角色管理】，选择相应角色，勾选"学生管理→分数查询"菜单及按钮权限。

## 5. 编译运行
```bash
# 后端编译
mvn clean install

# 启动后端服务
java -jar ruoyi-admin/target/ruoyi-admin.jar

# 前端（如果有 ruoyi-ui 目录）
cd ruoyi-ui
npm install
npm run dev
```

## 6. 功能说明
生成的学生分数查询功能包含：
- ✅ 列表查询（支持按学生姓名、学号、科目、考试日期范围筛选）
- ✅ 新增分数记录
- ✅ 修改分数记录
- ✅ 删除分数记录（逻辑删除）
- ✅ 批量删除
- ✅ Excel 导出
- ✅ 分页显示

## 7. 权限标识说明
- `student:score:list` - 查询权限
- `student:score:add` - 新增权限
- `student:score:edit` - 修改权限
- `student:score:remove` - 删除权限
- `student:score:export` - 导出权限
- `student:score:query` - 详情查询权限
