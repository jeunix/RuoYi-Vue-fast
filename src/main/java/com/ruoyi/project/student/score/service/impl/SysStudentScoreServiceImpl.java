package com.ruoyi.project.student.score.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.student.score.mapper.SysStudentScoreMapper;
import com.ruoyi.project.student.score.domain.SysStudentScore;
import com.ruoyi.project.student.score.service.ISysStudentScoreService;

/**
 * 学生分数Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-01-01
 */
@Service
public class SysStudentScoreServiceImpl implements ISysStudentScoreService 
{
    @Autowired
    private SysStudentScoreMapper sysStudentScoreMapper;

    /**
     * 查询学生分数
     *
     * @param scoreId 学生分数主键
     * @return 学生分数
     */
    @Override
    public SysStudentScore selectSysStudentScoreById(Long scoreId)
    {
        return sysStudentScoreMapper.selectSysStudentScoreById(scoreId);
    }

    /**
     * 查询学生分数列表
     *
     * @param sysStudentScore 学生分数
     * @return 学生分数
     */
    @Override
    public List<SysStudentScore> selectSysStudentScoreList(SysStudentScore sysStudentScore)
    {
        return sysStudentScoreMapper.selectSysStudentScoreList(sysStudentScore);
    }

    /**
     * 新增学生分数
     *
     * @param sysStudentScore 学生分数
     * @return 结果
     */
    @Override
    public int insertSysStudentScore(SysStudentScore sysStudentScore)
    {
        return sysStudentScoreMapper.insertSysStudentScore(sysStudentScore);
    }

    /**
     * 修改学生分数
     *
     * @param sysStudentScore 学生分数
     * @return 结果
     */
    @Override
    public int updateSysStudentScore(SysStudentScore sysStudentScore)
    {
        return sysStudentScoreMapper.updateSysStudentScore(sysStudentScore);
    }

    /**
     * 批量删除学生分数
     *
     * @param scoreIds 需要删除的学生分数主键
     * @return 结果
     */
    @Override
    public int deleteSysStudentScoreByIds(Long[] scoreIds)
    {
        return sysStudentScoreMapper.deleteSysStudentScoreByIds(scoreIds);
    }

    /**
     * 删除学生分数信息
     *
     * @param scoreId 学生分数主键
     * @return 结果
     */
    @Override
    public int deleteSysStudentScoreById(Long scoreId)
    {
        return sysStudentScoreMapper.deleteSysStudentScoreById(scoreId);
    }
}
