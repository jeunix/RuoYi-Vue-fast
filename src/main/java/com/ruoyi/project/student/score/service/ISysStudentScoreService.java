package com.ruoyi.project.student.score.service;

import java.util.List;
import com.ruoyi.project.student.score.domain.SysStudentScore;

/**
 * 学生分数Service接口
 * 
 * @author ruoyi
 * @date 2024-01-01
 */
public interface ISysStudentScoreService 
{
    /**
     * 查询学生分数
     *
     * @param scoreId 学生分数主键
     * @return 学生分数
     */
    public SysStudentScore selectSysStudentScoreById(Long scoreId);

    /**
     * 查询学生分数列表
     *
     * @param sysStudentScore 学生分数
     * @return 学生分数集合
     */
    public List<SysStudentScore> selectSysStudentScoreList(SysStudentScore sysStudentScore);

    /**
     * 新增学生分数
     *
     * @param sysStudentScore 学生分数
     * @return 结果
     */
    public int insertSysStudentScore(SysStudentScore sysStudentScore);

    /**
     * 修改学生分数
     *
     * @param sysStudentScore 学生分数
     * @return 结果
     */
    public int updateSysStudentScore(SysStudentScore sysStudentScore);

    /**
     * 批量删除学生分数
     *
     * @param scoreIds 需要删除的学生分数主键集合
     * @return 结果
     */
    public int deleteSysStudentScoreByIds(Long[] scoreIds);

    /**
     * 删除学生分数信息
     *
     * @param scoreId 学生分数主键
     * @return 结果
     */
    public int deleteSysStudentScoreById(Long scoreId);
}
