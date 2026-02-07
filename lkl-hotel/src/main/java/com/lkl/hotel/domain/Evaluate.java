package com.lkl.hotel.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;

/**
 * 酒店评价对象 h_evaluate
 * 
 * @author ruoyi
 * @date 2026-02-07
 */
public class Evaluate extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    private Long id;

    /** 酒店id */
    @Excel(name = "酒店id")
    private Long hotelId;

    /** 订单id */
    @Excel(name = "订单id")
    private Long orderId;

    /** 房间id */
    @Excel(name = "房间id")
    private Long roomId;

    /** 提交人 */
    @Excel(name = "提交人")
    private String submitPhone;

    /** 头像 */
    private String image;

    /** 名称 */
    @Excel(name = "名称")
    private String name;

    /** 评价内容 */
    @Excel(name = "评价内容")
    private String content;

    /** 是否评价（1=是） */
    @Excel(name = "是否评价", readConverterExp = "1==是")
    private Integer status;

    /** 评分 */
    @Excel(name = "评分")
    private Long score;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setHotelId(Long hotelId) 
    {
        this.hotelId = hotelId;
    }

    public Long getHotelId() 
    {
        return hotelId;
    }
    public void setOrderId(Long orderId) 
    {
        this.orderId = orderId;
    }

    public Long getOrderId() 
    {
        return orderId;
    }
    public void setRoomId(Long roomId) 
    {
        this.roomId = roomId;
    }

    public Long getRoomId() 
    {
        return roomId;
    }
    public void setSubmitPhone(String submitPhone) 
    {
        this.submitPhone = submitPhone;
    }

    public String getSubmitPhone() 
    {
        return submitPhone;
    }
    public void setImage(String image) 
    {
        this.image = image;
    }

    public String getImage() 
    {
        return image;
    }
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }
    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }
    public void setStatus(Integer status) 
    {
        this.status = status;
    }

    public Integer getStatus() 
    {
        return status;
    }
    public void setScore(Long score) 
    {
        this.score = score;
    }

    public Long getScore() 
    {
        return score;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("hotelId", getHotelId())
            .append("orderId", getOrderId())
            .append("roomId", getRoomId())
            .append("submitPhone", getSubmitPhone())
            .append("image", getImage())
            .append("name", getName())
            .append("content", getContent())
            .append("status", getStatus())
            .append("score", getScore())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
