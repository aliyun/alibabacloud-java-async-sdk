// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bssopenapi20230930.models;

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
 * {@link CreateReportDefinitionRequest} extends {@link RequestModel}
 *
 * <p>CreateReportDefinitionRequest</p>
 */
public class CreateReportDefinitionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BeginBillingCycle")
    private String beginBillingCycle;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncludeMembers")
    private String includeMembers;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("McProject")
    private String mcProject;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("McTableName")
    private String mcTableName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Nbid")
    private String nbid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NotSendOnNoData")
    private String notSendOnNoData;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OssBucketName")
    private String ossBucketName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OssBucketOwnerAccountId")
    private Long ossBucketOwnerAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OssBucketPath")
    private String ossBucketPath;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ReportSourceType")
    private String reportSourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String reportType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SendWithAttach")
    private String sendWithAttach;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SplitFileOnUserId")
    private String splitFileOnUserId;

    private CreateReportDefinitionRequest(Builder builder) {
        super(builder);
        this.beginBillingCycle = builder.beginBillingCycle;
        this.includeMembers = builder.includeMembers;
        this.mcProject = builder.mcProject;
        this.mcTableName = builder.mcTableName;
        this.nbid = builder.nbid;
        this.notSendOnNoData = builder.notSendOnNoData;
        this.ossBucketName = builder.ossBucketName;
        this.ossBucketOwnerAccountId = builder.ossBucketOwnerAccountId;
        this.ossBucketPath = builder.ossBucketPath;
        this.reportSourceType = builder.reportSourceType;
        this.reportType = builder.reportType;
        this.sendWithAttach = builder.sendWithAttach;
        this.splitFileOnUserId = builder.splitFileOnUserId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateReportDefinitionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return beginBillingCycle
     */
    public String getBeginBillingCycle() {
        return this.beginBillingCycle;
    }

    /**
     * @return includeMembers
     */
    public String getIncludeMembers() {
        return this.includeMembers;
    }

    /**
     * @return mcProject
     */
    public String getMcProject() {
        return this.mcProject;
    }

    /**
     * @return mcTableName
     */
    public String getMcTableName() {
        return this.mcTableName;
    }

    /**
     * @return nbid
     */
    public String getNbid() {
        return this.nbid;
    }

    /**
     * @return notSendOnNoData
     */
    public String getNotSendOnNoData() {
        return this.notSendOnNoData;
    }

    /**
     * @return ossBucketName
     */
    public String getOssBucketName() {
        return this.ossBucketName;
    }

    /**
     * @return ossBucketOwnerAccountId
     */
    public Long getOssBucketOwnerAccountId() {
        return this.ossBucketOwnerAccountId;
    }

    /**
     * @return ossBucketPath
     */
    public String getOssBucketPath() {
        return this.ossBucketPath;
    }

    /**
     * @return reportSourceType
     */
    public String getReportSourceType() {
        return this.reportSourceType;
    }

    /**
     * @return reportType
     */
    public String getReportType() {
        return this.reportType;
    }

    /**
     * @return sendWithAttach
     */
    public String getSendWithAttach() {
        return this.sendWithAttach;
    }

    /**
     * @return splitFileOnUserId
     */
    public String getSplitFileOnUserId() {
        return this.splitFileOnUserId;
    }

    public static final class Builder extends Request.Builder<CreateReportDefinitionRequest, Builder> {
        private String beginBillingCycle; 
        private String includeMembers; 
        private String mcProject; 
        private String mcTableName; 
        private String nbid; 
        private String notSendOnNoData; 
        private String ossBucketName; 
        private Long ossBucketOwnerAccountId; 
        private String ossBucketPath; 
        private String reportSourceType; 
        private String reportType; 
        private String sendWithAttach; 
        private String splitFileOnUserId; 

        private Builder() {
            super();
        } 

        private Builder(CreateReportDefinitionRequest request) {
            super(request);
            this.beginBillingCycle = request.beginBillingCycle;
            this.includeMembers = request.includeMembers;
            this.mcProject = request.mcProject;
            this.mcTableName = request.mcTableName;
            this.nbid = request.nbid;
            this.notSendOnNoData = request.notSendOnNoData;
            this.ossBucketName = request.ossBucketName;
            this.ossBucketOwnerAccountId = request.ossBucketOwnerAccountId;
            this.ossBucketPath = request.ossBucketPath;
            this.reportSourceType = request.reportSourceType;
            this.reportType = request.reportType;
            this.sendWithAttach = request.sendWithAttach;
            this.splitFileOnUserId = request.splitFileOnUserId;
        } 

        /**
         * <p>The start billing cycle for data push. After the subscription is created, the system automatically pushes data from the start billing cycle to the current time. This parameter is invalid for monthly billing PDF subscriptions, and historical data is not pushed again. Data within the recent year can be pushed at most.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-05</p>
         */
        public Builder beginBillingCycle(String beginBillingCycle) {
            this.putQueryParameter("BeginBillingCycle", beginBillingCycle);
            this.beginBillingCycle = beginBillingCycle;
            return this;
        }

        /**
         * <p>The email subscription configuration. Specifies whether to include enterprise multi-account members in bills.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder includeMembers(String includeMembers) {
            this.putQueryParameter("IncludeMembers", includeMembers);
            this.includeMembers = includeMembers;
            return this;
        }

        /**
         * <p>The name of the MC project.</p>
         * 
         * <strong>example:</strong>
         * <p>project</p>
         */
        public Builder mcProject(String mcProject) {
            this.putBodyParameter("McProject", mcProject);
            this.mcProject = mcProject;
            return this;
        }

        /**
         * <p>The name of the MC subscription table.</p>
         * 
         * <strong>example:</strong>
         * <p>table</p>
         */
        public Builder mcTableName(String mcTableName) {
            this.putBodyParameter("McTableName", mcTableName);
            this.mcTableName = mcTableName;
            return this;
        }

        /**
         * <p>The ID of the level-1 site. If this parameter is left empty, the ID of the site to which the current user belongs is used by default.</p>
         * 
         * <strong>example:</strong>
         * <p>2684201000001</p>
         */
        public Builder nbid(String nbid) {
            this.putQueryParameter("Nbid", nbid);
            this.nbid = nbid;
            return this;
        }

        /**
         * <p>The email subscription configuration. Specifies whether to skip sending emails when no bills are generated.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder notSendOnNoData(String notSendOnNoData) {
            this.putQueryParameter("NotSendOnNoData", notSendOnNoData);
            this.notSendOnNoData = notSendOnNoData;
            return this;
        }

        /**
         * <p>The name of the OSS bucket that stores the files.</p>
         * 
         * <strong>example:</strong>
         * <p>sh-bill</p>
         */
        public Builder ossBucketName(String ossBucketName) {
            this.putQueryParameter("OssBucketName", ossBucketName);
            this.ossBucketName = ossBucketName;
            return this;
        }

        /**
         * <p>The UID of the OSS owner that stores the files. Specify this parameter when a BID or reseller subscription needs to push files to the OSS bucket of a RAM user. The RAM user must be a subordinate account of the calling account and must be granted the AliyunConsumeDump2OSSRole permission. Regular users do not need to specify this parameter. The default value is the calling account.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567812345678</p>
         */
        public Builder ossBucketOwnerAccountId(Long ossBucketOwnerAccountId) {
            this.putQueryParameter("OssBucketOwnerAccountId", ossBucketOwnerAccountId);
            this.ossBucketOwnerAccountId = ossBucketOwnerAccountId;
            return this;
        }

        /**
         * <p>The storage path in the OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>bill/</p>
         */
        public Builder ossBucketPath(String ossBucketPath) {
            this.putQueryParameter("OssBucketPath", ossBucketPath);
            this.ossBucketPath = ossBucketPath;
            return this;
        }

        /**
         * <p>The subscription source. Valid values: OSS, MC, and MSC_EMAIL.</p>
         * 
         * <strong>example:</strong>
         * <p>OSS</p>
         */
        public Builder reportSourceType(String reportSourceType) {
            this.putBodyParameter("ReportSourceType", reportSourceType);
            this.reportSourceType = reportSourceType;
            return this;
        }

        /**
         * <p>The subscription type. Valid values:</p>
         * <ul>
         * <li>consumeDetailBillV2: consumption details (supported only by OSS and MC subscriptions).</li>
         * <li>splitDetailBillV2: split details (supported only by OSS and MC subscriptions).</li>
         * <li>costDetailBillV2: cost details (supported only by OSS and MC subscriptions).</li>
         * <li>monthBillOverview: monthly bill summary (supported only by OSS and MSC_EMAIL subscriptions).</li>
         * <li>focus: focus bills (supported only by OSS and MC subscriptions).</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>consumeDetailBillV2</p>
         */
        public Builder reportType(String reportType) {
            this.putQueryParameter("ReportType", reportType);
            this.reportType = reportType;
            return this;
        }

        /**
         * <p>The email subscription configuration. Specifies whether to include bill attachments in emails.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder sendWithAttach(String sendWithAttach) {
            this.putQueryParameter("SendWithAttach", sendWithAttach);
            this.sendWithAttach = sendWithAttach;
            return this;
        }

        /**
         * <p>The email subscription configuration. Specifies whether to split attachments by user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder splitFileOnUserId(String splitFileOnUserId) {
            this.putQueryParameter("SplitFileOnUserId", splitFileOnUserId);
            this.splitFileOnUserId = splitFileOnUserId;
            return this;
        }

        @Override
        public CreateReportDefinitionRequest build() {
            return new CreateReportDefinitionRequest(this);
        } 

    } 

}
