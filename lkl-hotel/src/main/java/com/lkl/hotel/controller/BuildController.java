package com.lkl.hotel.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;

import com.lkl.hotel.domain.Floor;
import com.lkl.hotel.service.IFloorService;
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
import com.lkl.common.annotation.Log;
import com.lkl.common.core.controller.BaseController;
import com.lkl.common.core.domain.AjaxResult;
import com.lkl.common.enums.BusinessType;
import com.lkl.hotel.domain.Build;
import com.lkl.hotel.service.IBuildService;
import com.lkl.common.utils.poi.ExcelUtil;
import com.lkl.common.core.page.TableDataInfo;

/**
 * 楼栋Controller
 *
 * @author lkl
 * @date 2025-05-16
 */
@RestController
@RequestMapping("/hotel/build")
public class BuildController extends BaseController {
    @Autowired
    private IBuildService buildService;

    @Autowired
    private IFloorService floorService;

    /**
     * 查询楼栋列表
     */
//    @PreAuthorize("@ss.hasPermi('hotel:build:list')")
    @GetMapping("/list")
    public TableDataInfo list(Build build) {
        startPage();
        List<Build> list = buildService.selectBuildList(build);
        return getDataTable(list);
    }

    @GetMapping("/option/list")
    public AjaxResult getOptionList(Build build) {
        //后面要根据酒店id查询

        //options: [{
        //          value: 'ziyuan',
        //          label: '资源',
        //          children: [{
        //            value: 'axure',
        //            label: 'Axure Components'
        //          }, {
        //            value: 'sketch',
        //            label: 'Sketch Templates'
        //          }, {
        //            value: 'jiaohu',
        //            label: '组件交互文档'
        //          }]
        //        }]

        List list3=new ArrayList();
        List<Build> list = buildService.selectBuildList(build);
        for (Build b : list) {


            List floorList2 = new ArrayList();


            Floor floor = new Floor();
            floor.setBuildId(b.getId());
            List<Floor> floorList = floorService.selectFloorList(floor);
            for (Floor f : floorList) {

                Map map = new HashMap();
                map.put("value", f.getId());
                map.put("label", f.getName());

                floorList2.add(map);

            }

            Map map = new HashMap();
            map.put("value", b.getId());
            map.put("label", b.getName());
            map.put("children", floorList2);
            list3.add(map);

        }


        return success(list3);
    }

    /**
     * 导出楼栋列表
     */
//    @PreAuthorize("@ss.hasPermi('hotel:build:export')")
    @Log(title = "楼栋", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Build build) {
        List<Build> list = buildService.selectBuildList(build);
        ExcelUtil<Build> util = new ExcelUtil<Build>(Build.class);
        util.exportExcel(response, list, "楼栋数据");
    }

    /**
     * 获取楼栋详细信息
     */
//    @PreAuthorize("@ss.hasPermi('hotel:build:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(buildService.selectBuildById(id));
    }

    /**
     * 新增楼栋
     */
//    @PreAuthorize("@ss.hasPermi('hotel:build:add')")
    @Log(title = "楼栋", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Build build) {
        return toAjax(buildService.insertBuild(build));
    }

    /**
     * 修改楼栋
     */
//    @PreAuthorize("@ss.hasPermi('hotel:build:edit')")
    @Log(title = "楼栋", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Build build) {
        return toAjax(buildService.updateBuild(build));
    }

    /**
     * 删除楼栋
     */
//    @PreAuthorize("@ss.hasPermi('hotel:build:remove')")
    @Log(title = "楼栋", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(buildService.deleteBuildByIds(ids));
    }
}
