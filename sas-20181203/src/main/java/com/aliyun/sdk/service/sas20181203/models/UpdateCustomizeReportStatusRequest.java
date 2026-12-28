// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link UpdateCustomizeReportStatusRequest} extends {@link RequestModel}
 *
 * <p>UpdateCustomizeReportStatusRequest</p>
 */
public class UpdateCustomizeReportStatusRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PinnedTime")
    private Long pinnedTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long reportId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportStatus")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer reportStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    private UpdateCustomizeReportStatusRequest(Builder builder) {
        super(builder);
        this.pinnedTime = builder.pinnedTime;
        this.reportId = builder.reportId;
        this.reportStatus = builder.reportStatus;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateCustomizeReportStatusRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return pinnedTime
     */
    public Long getPinnedTime() {
        return this.pinnedTime;
    }

    /**
     * @return reportId
     */
    public Long getReportId() {
        return this.reportId;
    }

    /**
     * @return reportStatus
     */
    public Integer getReportStatus() {
        return this.reportStatus;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static final class Builder extends Request.Builder<UpdateCustomizeReportStatusRequest, Builder> {
        private Long pinnedTime; 
        private Long reportId; 
        private Integer reportStatus; 
        private Long resourceDirectoryAccountId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateCustomizeReportStatusRequest request) {
            super(request);
            this.pinnedTime = request.pinnedTime;
            this.reportId = request.reportId;
            this.reportStatus = request.reportStatus;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
        } 

        /**
         * <p>The pin time. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1717430400000</p>
         */
        public Builder pinnedTime(Long pinnedTime) {
            this.putQueryParameter("PinnedTime", pinnedTime);
            this.pinnedTime = pinnedTime;
            return this;
        }

        /**
         * <p>The report ID.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeCustomizeReportList~~">DescribeCustomizeReportList</a> operation to retrieve this parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        public Builder reportId(Long reportId) {
            this.putQueryParameter("ReportId", reportId);
            this.reportId = reportId;
            return this;
        }

        /**
         * <p>The report status. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Disabled.</li>
         * <li><strong>1</strong>: Enabled.</li>
         * </ul>
         * <p>This parameter is required.</p>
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
         * <p>The ID of the resource folder member accounts (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        @Override
        public UpdateCustomizeReportStatusRequest build() {
            return new UpdateCustomizeReportStatusRequest(this);
        } 

    } 

}
