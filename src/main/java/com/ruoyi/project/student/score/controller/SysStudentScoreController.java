package com.ruoyi.project.student.score.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.framework.aspectj.lang.annotation.Log;
import com.ruoyi.framework.aspectj.lang.enums.BusinessType;
import com.ruoyi.project.student.score.domain.SysStudentScore;
import com.ruoyi.project.student.score.service.ISysStudentScoreService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * 学生分数Controller
 * 
 * @author ruoyi
 * @date 2024-01-01
 */
@RestController
@RequestMapping("/student/score")
public class SysStudentScoreController extends BaseController
{
    @Autowired
    private ISysStudentScoreService sysStudentScoreService;

    /**
     * 查询学生分数列表
     */
    @PreAuthorize("@ss.hasPermi('student:score:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysStudentScore sysStudentScore)
    {
        startPage();
        List<SysStudentScore> list = sysStudentScoreService.selectSysStudentScoreList(sysStudentScore);
        return getDataTable(list);
    }

    /**
     * 导出学生分数列表
     */
    @PreAuthorize("@ss.hasPermi('student:score:export')")
    @Log(title = "学生分数", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysStudentScore sysStudentScore)
    {
        List<SysStudentScore> list = sysStudentScoreService.selectSysStudentScoreList(sysStudentScore);
        ExcelUtil<SysStudentScore> util = new ExcelUtil<SysStudentScore>(SysStudentScore.class);
        util.exportExcel(response, list, "学生分数");
    }

    /**
     * 获取学生分数详细信息
     */
    @PreAuthorize("@ss.hasPermi('student:score:query')")
    @GetMapping(value = "/{scoreId}")
    public AjaxResult getInfo(@PathVariable("scoreId") Long scoreId)
    {
        return success(sysStudentScoreService.selectSysStudentScoreById(scoreId));
    }

    /**
     * 新增学生分数
     */
    @PreAuthorize("@ss.hasPermi('student:score:add')")
    @Log(title = "学生分数", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysStudentScore sysStudentScore)
    {
        return toAjax(sysStudentScoreService.insertSysStudentScore(sysStudentScore));
    }

    /**
     * 修改学生分数
     */
    @PreAuthorize("@ss.hasPermi('student:score:edit')")
    @Log(title = "学生分数", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysStudentScore sysStudentScore)
    {
        return toAjax(sysStudentScoreService.updateSysStudentScore(sysStudentScore));
    }

    /**
     * 删除学生分数
     */
    @PreAuthorize("@ss.hasPermi('student:score:remove')")
    @Log(title = "学生分数", businessType = BusinessType.DELETE)
	@DeleteMapping("/{scoreIds}")
    public AjaxResult remove(@PathVariable Long[] scoreIds)
    {
        return toAjax(sysStudentScoreService.deleteSysStudentScoreByIds(scoreIds));
    }
}
