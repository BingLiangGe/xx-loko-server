package com.lkl.hotel.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;

/**
 * 入住人（客人）对象 h_guests
 * 
 * @author ruoyi
 * @date 2026-01-19
 */
public class Guests extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 入住订单id */
    @Excel(name = "入住订单id")
    private Long orderId;

    /** 姓名 */
    @Excel(name = "姓名")
    private String name;

    /** 手机号 */
    @Excel(name = "手机号")
    private String phone;

    /** 身份证或其他身份证明编号 */
    @Excel(name = "身份证或其他身份证明编号")
    private String idNumber;

    /** 实际入住时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Excel(name = "实际入住时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date liveInAt;

    /** 实际离店时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Excel(name = "实际离店时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date liveOutAt;

    /** 客人状态：0=未到, 1=已入住, 2=已离店 */
    @Excel(name = "客人状态：0=未到, 1=已入住, 2=已离店")
    private Integer status;

    /** 是否主入住人（用于联系、账单等） */
    @Excel(name = "是否主入住人", readConverterExp = "用=于联系、账单等")
    private Integer isMain;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setOrderId(Long orderId) 
    {
        this.orderId = orderId;
    }

    public Long getOrderId() 
    {
        return orderId;
    }
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }
    public void setPhone(String phone) 
    {
        this.phone = phone;
    }

    public String getPhone() 
    {
        return phone;
    }
    public void setIdNumber(String idNumber) 
    {
        this.idNumber = idNumber;
    }

    public String getIdNumber() 
    {
        return idNumber;
    }
    public void setLiveInAt(Date liveInAt) 
    {
        this.liveInAt = liveInAt;
    }

    public Date getLiveInAt() 
    {
        return liveInAt;
    }
    public void setLiveOutAt(Date liveOutAt) 
    {
        this.liveOutAt = liveOutAt;
    }

    public Date getLiveOutAt() 
    {
        return liveOutAt;
    }
    public void setStatus(Integer status) 
    {
        this.status = status;
    }

    public Integer getStatus() 
    {
        return status;
    }
    public void setIsMain(Integer isMain) 
    {
        this.isMain = isMain;
    }

    public Integer getIsMain() 
    {
        return isMain;
    }
    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderId", getOrderId())
            .append("name", getName())
            .append("phone", getPhone())
            .append("idNumber", getIdNumber())
            .append("liveInAt", getLiveInAt())
            .append("liveOutAt", getLiveOutAt())
            .append("status", getStatus())
            .append("isMain", getIsMain())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
