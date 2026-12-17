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
 * {@link GetCustomerReportListRequest} extends {@link RequestModel}
 *
 * <p>GetCustomerReportListRequest</p>
 */
public class GetCustomerReportListRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ApplyType")
    private Integer applyType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessRelationType")
    private Integer businessRelationType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomerAccount")
    private String customerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomerPk")
    private Long customerPk;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNum")
    @com.aliyun.core.annotation.Validation(required = true, minimum = 1)
    private Integer pageNum;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 20, minimum = 1)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportInvalidTimeEnd")
    private Long reportInvalidTimeEnd;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportInvalidTimeStart")
    private Long reportInvalidTimeStart;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportName")
    private String reportName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportStatus")
    private Integer reportStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportTimeEnd")
    private Long reportTimeEnd;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportTimeStart")
    private Long reportTimeStart;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SceneType")
    private Integer sceneType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SubmittedByAccount")
    private String submittedByAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SubmittedByName")
    private String submittedByName;

    private GetCustomerReportListRequest(Builder builder) {
        super(builder);
        this.applyType = builder.applyType;
        this.businessRelationType = builder.businessRelationType;
        this.customerAccount = builder.customerAccount;
        this.customerPk = builder.customerPk;
        this.pageNum = builder.pageNum;
        this.pageSize = builder.pageSize;
        this.reportInvalidTimeEnd = builder.reportInvalidTimeEnd;
        this.reportInvalidTimeStart = builder.reportInvalidTimeStart;
        this.reportName = builder.reportName;
        this.reportStatus = builder.reportStatus;
        this.reportTimeEnd = builder.reportTimeEnd;
        this.reportTimeStart = builder.reportTimeStart;
        this.sceneType = builder.sceneType;
        this.submittedByAccount = builder.submittedByAccount;
        this.submittedByName = builder.submittedByName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCustomerReportListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return applyType
     */
    public Integer getApplyType() {
        return this.applyType;
    }

    /**
     * @return businessRelationType
     */
    public Integer getBusinessRelationType() {
        return this.businessRelationType;
    }

    /**
     * @return customerAccount
     */
    public String getCustomerAccount() {
        return this.customerAccount;
    }

    /**
     * @return customerPk
     */
    public Long getCustomerPk() {
        return this.customerPk;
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
     * @return reportInvalidTimeEnd
     */
    public Long getReportInvalidTimeEnd() {
        return this.reportInvalidTimeEnd;
    }

    /**
     * @return reportInvalidTimeStart
     */
    public Long getReportInvalidTimeStart() {
        return this.reportInvalidTimeStart;
    }

    /**
     * @return reportName
     */
    public String getReportName() {
        return this.reportName;
    }

    /**
     * @return reportStatus
     */
    public Integer getReportStatus() {
        return this.reportStatus;
    }

    /**
     * @return reportTimeEnd
     */
    public Long getReportTimeEnd() {
        return this.reportTimeEnd;
    }

    /**
     * @return reportTimeStart
     */
    public Long getReportTimeStart() {
        return this.reportTimeStart;
    }

    /**
     * @return sceneType
     */
    public Integer getSceneType() {
        return this.sceneType;
    }

    /**
     * @return submittedByAccount
     */
    public String getSubmittedByAccount() {
        return this.submittedByAccount;
    }

    /**
     * @return submittedByName
     */
    public String getSubmittedByName() {
        return this.submittedByName;
    }

    public static final class Builder extends Request.Builder<GetCustomerReportListRequest, Builder> {
        private Integer applyType; 
        private Integer businessRelationType; 
        private String customerAccount; 
        private Long customerPk; 
        private Integer pageNum; 
        private Integer pageSize; 
        private Long reportInvalidTimeEnd; 
        private Long reportInvalidTimeStart; 
        private String reportName; 
        private Integer reportStatus; 
        private Long reportTimeEnd; 
        private Long reportTimeStart; 
        private Integer sceneType; 
        private String submittedByAccount; 
        private String submittedByName; 

        private Builder() {
            super();
        } 

        private Builder(GetCustomerReportListRequest request) {
            super(request);
            this.applyType = request.applyType;
            this.businessRelationType = request.businessRelationType;
            this.customerAccount = request.customerAccount;
            this.customerPk = request.customerPk;
            this.pageNum = request.pageNum;
            this.pageSize = request.pageSize;
            this.reportInvalidTimeEnd = request.reportInvalidTimeEnd;
            this.reportInvalidTimeStart = request.reportInvalidTimeStart;
            this.reportName = request.reportName;
            this.reportStatus = request.reportStatus;
            this.reportTimeEnd = request.reportTimeEnd;
            this.reportTimeStart = request.reportTimeStart;
            this.sceneType = request.sceneType;
            this.submittedByAccount = request.submittedByAccount;
            this.submittedByName = request.submittedByName;
        } 

        /**
         * <p>The application type. Valid values:</p>
         * <ul>
         * <li>1: Customer registration.</li>
         * <li>2: Multi-account association.</li>
         * <li>3: QR code registration.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder applyType(Integer applyType) {
            this.putQueryParameter("ApplyType", applyType);
            this.applyType = applyType;
            return this;
        }

        /**
         * <p>The account association type. Valid values:</p>
         * <ul>
         * <li>1: Cloud association.</li>
         * <li>2: MaaS association.</li>
         * <li>3: Cloud and MaaS association.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder businessRelationType(Integer businessRelationType) {
            this.putQueryParameter("BusinessRelationType", businessRelationType);
            this.businessRelationType = businessRelationType;
            return this;
        }

        /**
         * <p>The customer account.</p>
         * 
         * <strong>example:</strong>
         * <p>test_123</p>
         */
        public Builder customerAccount(String customerAccount) {
            this.putQueryParameter("CustomerAccount", customerAccount);
            this.customerAccount = customerAccount;
            return this;
        }

        /**
         * <p>The account ID (customer UID).</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        public Builder customerPk(Long customerPk) {
            this.putQueryParameter("CustomerPk", customerPk);
            this.customerPk = customerPk;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. Default value: 1.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNum(Integer pageNum) {
            this.putQueryParameter("PageNum", pageNum);
            this.pageNum = pageNum;
            return this;
        }

        /**
         * <p>The number of entries per page. Default value: 10. Maximum value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The end time of the registration invalidation. The value is a millisecond timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1741008566000</p>
         */
        public Builder reportInvalidTimeEnd(Long reportInvalidTimeEnd) {
            this.putQueryParameter("ReportInvalidTimeEnd", reportInvalidTimeEnd);
            this.reportInvalidTimeEnd = reportInvalidTimeEnd;
            return this;
        }

        /**
         * <p>The start time of the registration invalidation. The value is a millisecond timestamp and cannot be later than the end time.</p>
         * 
         * <strong>example:</strong>
         * <p>1727789348000</p>
         */
        public Builder reportInvalidTimeStart(Long reportInvalidTimeStart) {
            this.putQueryParameter("ReportInvalidTimeStart", reportInvalidTimeStart);
            this.reportInvalidTimeStart = reportInvalidTimeStart;
            return this;
        }

        /**
         * <p>The name of the registration.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San customer registration</p>
         */
        public Builder reportName(String reportName) {
            this.putQueryParameter("ReportName", reportName);
            this.reportName = reportName;
            return this;
        }

        /**
         * <p>The registration status. Valid values:</p>
         * <ul>
         * <li>1: Applied.</li>
         * <li>2: Invalidated.</li>
         * <li>3: Associated.</li>
         * <li>4: Registered.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder reportStatus(Integer reportStatus) {
            this.putQueryParameter("ReportStatus", reportStatus);
            this.reportStatus = reportStatus;
            return this;
        }

        /**
         * <p>The end time of the registration. The value is a millisecond timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1741008566000</p>
         */
        public Builder reportTimeEnd(Long reportTimeEnd) {
            this.putQueryParameter("ReportTimeEnd", reportTimeEnd);
            this.reportTimeEnd = reportTimeEnd;
            return this;
        }

        /**
         * <p>The start time of the registration. The value is a millisecond timestamp and cannot be later than the end time.</p>
         * 
         * <strong>example:</strong>
         * <p>1727789348000</p>
         */
        public Builder reportTimeStart(Long reportTimeStart) {
            this.putQueryParameter("ReportTimeStart", reportTimeStart);
            this.reportTimeStart = reportTimeStart;
            return this;
        }

        /**
         * <p>The registration type. Valid values:</p>
         * <ul>
         * <li>1: Purely new (for cloud association or MaaS association).</li>
         * <li>2: Public pool without consumption (for cloud association) or customer with an existing account (for MaaS association).</li>
         * <li>3: Public pool with consumption (for cloud association).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder sceneType(Integer sceneType) {
            this.putQueryParameter("SceneType", sceneType);
            this.sceneType = sceneType;
            return this;
        }

        /**
         * <p>The account of the submitter. Exact match is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>test_123</p>
         */
        public Builder submittedByAccount(String submittedByAccount) {
            this.putQueryParameter("SubmittedByAccount", submittedByAccount);
            this.submittedByAccount = submittedByAccount;
            return this;
        }

        /**
         * <p>The name of the submitter. Fuzzy match is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        public Builder submittedByName(String submittedByName) {
            this.putQueryParameter("SubmittedByName", submittedByName);
            this.submittedByName = submittedByName;
            return this;
        }

        @Override
        public GetCustomerReportListRequest build() {
            return new GetCustomerReportListRequest(this);
        } 

    } 

}
