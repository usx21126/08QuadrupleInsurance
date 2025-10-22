package com.itheima.sfbx.insurance.web;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import com.itheima.sfbx.framework.commons.basic.ResponseResult;
import com.itheima.sfbx.framework.commons.utils.EmptyUtil;
import com.itheima.sfbx.framework.commons.utils.ResponseResultBuild;
import com.itheima.sfbx.insurance.dto.SafeguardVO;
import com.itheima.sfbx.insurance.service.ISafeguardService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/safeguard")
@Api(tags = "保险保障项")
public class SafeguardController {

    @Autowired
    private ISafeguardService safeguardService;
    /**
     * 保险保障项分页
     * @param safeguardVO
     * @param pageNum
     * @param pageSize
     * @return
     */
    @PostMapping("/page/{pageNum}/{pageSize}")
    @ApiOperation(value = "保险保障项分页",notes = "保险保障项分页")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "safeguardVO", value = "查询条件", required = true, dataType = "SafeguardVO"),
            @ApiImplicitParam(name = "pageNum", value = "页码", required = true, dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", value = "每页数量", required = true, dataType = "Integer")
    })
    @ApiOperationSupport(includeParameters = {"safeguardVO.safeguardKey","safeguardVO.safeguardKeyName","safeguardVO.safeguardVal","safeguardVO.safeguardType","safeguardVO.sortNo","safeguardVO.remake","safeguardVO.checkedIds"})
    public ResponseResult<Page<SafeguardVO>> findSafeguardPage(@RequestBody SafeguardVO safeguardVO,
                                                               @PathVariable Integer pageNum,
                                                               @PathVariable Integer pageSize){
        Page<SafeguardVO> page = safeguardService.findPage(safeguardVO, pageNum, pageSize);
        return ResponseResultBuild.successBuild(page);
    }

    /**
     * 新建保障项
     * @param safeguardVO
     * @return
     */
    @PutMapping
    @ApiOperation(value = "修改保险保障项",notes = "修改保险保障项")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "safeguardVO", value = "修改条件", required = true, dataType = "SafeguardVO")
    })
    @ApiOperationSupport(includeParameters = {"safeguardVO.id","safeguardVO.safeguardKey","safeguardVO.safeguardKeyName","safeguardVO.safeguardVal","safeguardVO.safeguardType","safeguardVO.sortNo","safeguardVO.remake"})
    public ResponseResult<SafeguardVO> saveSafeguard(@RequestBody SafeguardVO safeguardVO){
        return ResponseResultBuild.successBuild(safeguardService.save(safeguardVO));
    }

    /**
     * 修改保障项
     * @param safeguardVO
     * @return
     */
    @PatchMapping
    @ApiOperation(value = "修改保险保障项",notes = "修改保险保障项")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "safeguardVO", value = "修改条件", required = true, dataType = "SafeguardVO")
    })
    @ApiOperationSupport(includeParameters = {"safeguardVO.id","safeguardVO.safeguardKey","safeguardVO.safeguardKeyName","safeguardVO.safeguardVal","safeguardVO.safeguardType","safeguardVO.sortNo","safeguardVO.remake"})
    public ResponseResult<Boolean> updateSafeguard(@RequestBody SafeguardVO safeguardVO){
        return ResponseResultBuild.successBuild(safeguardService.update(safeguardVO));
    }

    /**
     * 删除保障项
     * @param safeguardVO
     * @return
     */
    @DeleteMapping
    @ApiOperation(value = "删除保险保障项",notes = "删除保险保障项")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "safeguardVO", value = "删除条件", required = true, dataType = "SafeguardVO")
    })
    @ApiOperationSupport(includeParameters = {"safeguardVO.checkedIds"})
    public ResponseResult<Boolean> deleteSafeguard(@RequestBody SafeguardVO safeguardVO){
        return ResponseResultBuild.successBuild(safeguardService.delete(safeguardVO.getCheckedIds()));
    }
    /**
     * 查询保障项列表
     * @param safeguardVO
     * @return
     */
    @PostMapping("/list")
    @ApiOperation(value = "查询保险保障项列表",notes = "查询保险保障项列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "safeguardVO", value = "查询条件", required = true, dataType = "SafeguardVO")
    })
    @ApiOperationSupport(includeParameters = {"safeguardVO.safeguardKey","safeguardVO.safeguardKeyName","safeguardVO.safeguardVal","safeguardVO.safeguardType","safeguardVO.sortNo","safeguardVO.remake"})
    public ResponseResult<List<SafeguardVO>> findSafeguardList(@RequestBody SafeguardVO safeguardVO){
        List<SafeguardVO> list = safeguardService.findList(safeguardVO);
        return ResponseResultBuild.successBuild(list);
    }

}
