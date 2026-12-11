// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agency20250227.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link VisitListRequest} extends {@link RequestModel}
 *
 * <p>VisitListRequest</p>
 */
public class VisitListRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CreatorName")
    private String creatorName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CustomerName")
    private String customerName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CustomerUid")
    private Long customerUid;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PageNum")
    private Integer pageNum;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Status")
    private Integer status;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("VisitBeginDate")
    private String visitBeginDate;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("VisitEndDate")
    private String visitEndDate;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("VisitId")
    private Long visitId;

    private VisitListRequest(Builder builder) {
        super(builder);
        this.creatorName = builder.creatorName;
        this.customerName = builder.customerName;
        this.customerUid = builder.customerUid;
        this.pageNum = builder.pageNum;
        this.pageSize = builder.pageSize;
        this.status = builder.status;
        this.visitBeginDate = builder.visitBeginDate;
        this.visitEndDate = builder.visitEndDate;
        this.visitId = builder.visitId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static VisitListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return creatorName
     */
    public String getCreatorName() {
        return this.creatorName;
    }

    /**
     * @return customerName
     */
    public String getCustomerName() {
        return this.customerName;
    }

    /**
     * @return customerUid
     */
    public Long getCustomerUid() {
        return this.customerUid;
    }

    /**
     * @return pageNum
     */
    public Integer getPageNum() {
        return this.pageNum;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return status
     */
    public Integer getStatus() {
        return this.status;
    }

    /**
     * @return visitBeginDate
     */
    public String getVisitBeginDate() {
        return this.visitBeginDate;
    }

    /**
     * @return visitEndDate
     */
    public String getVisitEndDate() {
        return this.visitEndDate;
    }

    /**
     * @return visitId
     */
    public Long getVisitId() {
        return this.visitId;
    }

    public static final class Builder extends Request.Builder<VisitListRequest, Builder> {
        private String creatorName; 
        private String customerName; 
        private Long customerUid; 
        private Integer pageNum; 
        private Integer pageSize; 
        private Integer status; 
        private String visitBeginDate; 
        private String visitEndDate; 
        private Long visitId; 

        private Builder() {
            super();
        } 

        private Builder(VisitListRequest request) {
            super(request);
            this.creatorName = request.creatorName;
            this.customerName = request.customerName;
            this.customerUid = request.customerUid;
            this.pageNum = request.pageNum;
            this.pageSize = request.pageSize;
            this.status = request.status;
            this.visitBeginDate = request.visitBeginDate;
            this.visitEndDate = request.visitEndDate;
            this.visitId = request.visitId;
        } 

        /**
         * <p>The name of the visitor.</p>
         * 
         * <strong>example:</strong>
         * <p>abc</p>
         */
        public Builder creatorName(String creatorName) {
            this.putQueryParameter("CreatorName", creatorName);
            this.creatorName = creatorName;
            return this;
        }

        /**
         * <p>The customer name. Fuzzy match is supported. This parameter is optional.</p>
         * 
         * <strong>example:</strong>
         * <p>XXXX Co., Ltd</p>
         */
        public Builder customerName(String customerName) {
            this.putBodyParameter("CustomerName", customerName);
            this.customerName = customerName;
            return this;
        }

        /**
         * <p>The customer UID. This parameter is optional.</p>
         * 
         * <strong>example:</strong>
         * <p>5625862916391497</p>
         */
        public Builder customerUid(Long customerUid) {
            this.putBodyParameter("CustomerUid", customerUid);
            this.customerUid = customerUid;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNum(Integer pageNum) {
            this.putBodyParameter("PageNum", pageNum);
            this.pageNum = pageNum;
            return this;
        }

        /**
         * <p>The number of entries per page. Default value: 20. Maximum value: 100.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putBodyParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The status of the visit note.</p>
         * <ul>
         * <li>2: No note recorded.</li>
         * <li>3: Note recorded.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder status(Integer status) {
            this.putBodyParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The lower limit of the visit plan start date. Format: yyyy-MM-dd. This parameter is optional.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01</p>
         */
        public Builder visitBeginDate(String visitBeginDate) {
            this.putBodyParameter("VisitBeginDate", visitBeginDate);
            this.visitBeginDate = visitBeginDate;
            return this;
        }

        /**
         * <p>The upper limit of the visit plan start date. Format: yyyy-MM-dd. This parameter is optional.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-01</p>
         */
        public Builder visitEndDate(String visitEndDate) {
            this.putBodyParameter("VisitEndDate", visitEndDate);
            this.visitEndDate = visitEndDate;
            return this;
        }

        /**
         * <p>The visit ID. Exact match is supported. This parameter is optional.</p>
         * 
         * <strong>example:</strong>
         * <p>1234</p>
         */
        public Builder visitId(Long visitId) {
            this.putBodyParameter("VisitId", visitId);
            this.visitId = visitId;
            return this;
        }

        @Override
        public VisitListRequest build() {
            return new VisitListRequest(this);
        } 

    } 

}
