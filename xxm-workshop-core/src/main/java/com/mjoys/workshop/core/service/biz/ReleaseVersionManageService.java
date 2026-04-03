package com.mjoys.workshop.core.service.biz;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.mjoys.workshop.common.constants.BusinessConstants;
import com.mjoys.workshop.core.dto.ReleaseVersionAcceptDTO;
import com.mjoys.workshop.core.dto.ReleaseVersionDto;
import com.mjoys.workshop.core.dto.VersionServiceDto;
import com.mjoys.workshop.core.entity.AcceptForm;
import com.mjoys.workshop.core.entity.AcceptItem;
import com.mjoys.workshop.core.entity.ReleaseVersionEntity;
import com.mjoys.workshop.core.service.db.*;
import com.mjoys.workshop.core.vo.ReleaseVersionVo;
import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReleaseVersionManageService {
    @Resource
    private IReleaseVersionService releaseVersionService;

    @Resource
    private IServiceInfoService serviceInfoService;

    @Resource
    private IVersionServiceInfoService versionServiceInfoService;

    @Autowired
    private IAcceptItemService acceptItemService;

    @Autowired
    private IAcceptFormService acceptFormService;

    /**
     * 获取所有的发布版本
     * @param releaseVersionModule 发版模块：1-象小秘系统，2-QA 模型，3-ASR 模型，4-TTS 模型
     * @return
     */
    public List<String> getReleaseVersion(Integer releaseVersionModule) {
        List<String> list=releaseVersionService.getReleaseVersion(releaseVersionModule);
        return list;
    }

    /**
     * 获取发布版本列表
     * @param versionInfoDto
     * @return
     */
    public List<ReleaseVersionVo> getReleaseVersionList(ReleaseVersionDto versionInfoDto) {
        return releaseVersionService.getReleaseVersionList(versionInfoDto);
    }

    /**
     * 获取发布版本信息
     * @param versionInfoDto
     * @return
     */
    public ReleaseVersionVo getReleaseInfo(ReleaseVersionDto versionInfoDto) {

        return releaseVersionService.getReleaseInfo(versionInfoDto);
    }

    /**
     * 添加发布版本
     * @param versionInfoDto
     * @return
     */
    public ReleaseVersionVo addReleaseVersion(ReleaseVersionDto versionInfoDto) {
        //1、添加发布版本
        ReleaseVersionVo vo= releaseVersionService.addReleaseVersion(versionInfoDto);
        vo.setStatus(BusinessConstants.ReleaseInfo.DEVELOPING);
        return vo;
    }

    /**
     * 更新发布版本
     * @param releaseVersionDto
     * @return
     */
    public Boolean updateReleaseVersion(ReleaseVersionDto releaseVersionDto) {

        return releaseVersionService.updateReleaseVersion(releaseVersionDto);
    }

    public Boolean delReleaseVersion(Integer id) {
        Boolean a = releaseVersionService.delReleaseVersion(id);
        return a;
    }
    public Long releaseVersionCount(ReleaseVersionDto releaseVersionDto) {
        LambdaQueryWrapper<ReleaseVersionEntity> wrapper = new LambdaQueryWrapper<ReleaseVersionEntity>().eq(!Strings.isBlank(releaseVersionDto.getReleaseVersion()), ReleaseVersionEntity::getReleaseVersion, releaseVersionDto.getReleaseVersion())
                .eq(!Strings.isBlank(releaseVersionDto.getVersionInfo()),ReleaseVersionEntity::getVersionInfo,releaseVersionDto.getVersionInfo())
                .eq(releaseVersionDto.getReleaseVersionModule() != null, ReleaseVersionEntity::getReleaseVersionModule, releaseVersionDto.getReleaseVersionModule());
        return releaseVersionService.count(wrapper);
    }



    public List<ReleaseVersionVo> getReleaseVersionInfo() {
        List<ReleaseVersionEntity> list = releaseVersionService.getReleaseVersionInfo();
        if (list == null){
            return null;
        }
        List<ReleaseVersionVo> voList = list.stream().map(ReleaseVersionEntity::toVo).collect(Collectors.toList());
        return voList;
    }

    @Transactional
    public int accept(ReleaseVersionAcceptDTO acceptDTO,String username) {
        //遍历验收单，确定是通过还是不通过
        boolean pass = acceptDTO.getItemList().stream()
                .noneMatch(item -> BusinessConstants.Accept.ACCEPT_RESULT_NOT_PASS.equals(item.getItemResult()));

        //保存验收单基本信息
        AcceptForm acceptForm = new AcceptForm();
        acceptForm.setReleaseVersionId(acceptDTO.getReleaseVersionId())
                .setAcceptor(username)
                .setOverallRemark(acceptDTO.getRemark())
                .setOverallResult(pass ? BusinessConstants.Accept.ACCEPT_RESULT_PASS : BusinessConstants.Accept.ACCEPT_RESULT_NOT_PASS);
        acceptFormService.save(acceptForm);
        //保存验收单明细
        List<AcceptItem> itemList = new ArrayList<>(acceptDTO.getItemList().size());
        acceptDTO.getItemList().forEach(item -> itemList.add(new AcceptItem().setAcceptFormId(acceptForm.getId()).setItemIndex(item.getItemIndex()).setItemResult(item.getItemResult()).setItemRemark(item.getItemRemark())));
        acceptItemService.saveBatch(itemList);
        //更新发布版本信息
        Integer status = pass ?  BusinessConstants.ReleaseInfo.RELEASED: BusinessConstants.ReleaseInfo.SANDBOX_ACCEPT_NOT_PASS;
        releaseVersionService.updateById(new ReleaseVersionEntity().setId(acceptDTO.getReleaseVersionId()).setStatus(status));
        return status;
    }
}
