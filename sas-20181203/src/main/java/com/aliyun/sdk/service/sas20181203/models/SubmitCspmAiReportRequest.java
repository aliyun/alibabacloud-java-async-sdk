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
 * {@link SubmitCspmAiReportRequest} extends {@link RequestModel}
 *
 * <p>SubmitCspmAiReportRequest</p>
 */
public class SubmitCspmAiReportRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CheckScope")
    private String checkScope;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IdempotentKey")
    private String idempotentKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Mode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String mode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportName")
    private String reportName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private Long startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskId")
    private String taskId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Vendors")
    private java.util.List<String> vendors;

    private SubmitCspmAiReportRequest(Builder builder) {
        super(builder);
        this.checkScope = builder.checkScope;
        this.endTime = builder.endTime;
        this.idempotentKey = builder.idempotentKey;
        this.lang = builder.lang;
        this.mode = builder.mode;
        this.reportName = builder.reportName;
        this.startTime = builder.startTime;
        this.taskId = builder.taskId;
        this.vendors = builder.vendors;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitCspmAiReportRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return checkScope
     */
    public String getCheckScope() {
        return this.checkScope;
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return idempotentKey
     */
    public String getIdempotentKey() {
        return this.idempotentKey;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return mode
     */
    public String getMode() {
        return this.mode;
    }

    /**
     * @return reportName
     */
    public String getReportName() {
        return this.reportName;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @return vendors
     */
    public java.util.List<String> getVendors() {
        return this.vendors;
    }

    public static final class Builder extends Request.Builder<SubmitCspmAiReportRequest, Builder> {
        private String checkScope; 
        private Long endTime; 
        private String idempotentKey; 
        private String lang; 
        private String mode; 
        private String reportName; 
        private Long startTime; 
        private String taskId; 
        private java.util.List<String> vendors; 

        private Builder() {
            super();
        } 

        private Builder(SubmitCspmAiReportRequest request) {
            super(request);
            this.checkScope = request.checkScope;
            this.endTime = request.endTime;
            this.idempotentKey = request.idempotentKey;
            this.lang = request.lang;
            this.mode = request.mode;
            this.reportName = request.reportName;
            this.startTime = request.startTime;
            this.taskId = request.taskId;
            this.vendors = request.vendors;
        } 

        /**
         * <p>The scope of check items. The value is a JSON array string. Each element contains the following fields: type (the level-1 category of the check item standard, which is the Type value returned by ListCheckStandard, such as AISPM, IDENTITY_PERMISSION, RISK, and COMPLIANCE) and standardIds (an array of level-2 category standard IDs, which are the Id values returned by ListCheckStandard). This parameter is required and must be a non-empty JSON array. Otherwise, the system returns InvalidParam.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;type&quot;:&quot;AISPM&quot;,&quot;standardIds&quot;:[1,2]},{&quot;type&quot;:&quot;COMPLIANCE&quot;,&quot;standardIds&quot;:[4,39]}]</p>
         */
        public Builder checkScope(String checkScope) {
            this.putQueryParameter("CheckScope", checkScope);
            this.checkScope = checkScope;
            return this;
        }

        /**
         * <p>The end time of the statistical scope for the report data. The value is a UNIX timestamp in milliseconds. This parameter is required and must be later than the value of StartTime. Otherwise, the system returns InvalidParam.</p>
         * 
         * <strong>example:</strong>
         * <p>1779178400000</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The reserved parameter. The server in the current version does not consume this parameter. Specifying this parameter does not take effect.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-idempotent-key</p>
         */
        public Builder idempotentKey(String idempotentKey) {
            this.putQueryParameter("IdempotentKey", idempotentKey);
            this.idempotentKey = idempotentKey;
            return this;
        }

        /**
         * <p>The rendering language of the report. The value is stored in the filter snapshot and passed to the rendering service during the PDF rendering phase. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese</li>
         * <li><strong>en</strong>: English</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The report generation mode. Currently, only <strong>HISTORY_DATA</strong> (generates a report based on historical check data) is supported. If you specify other values, the system returns InvalidParam. This parameter is required.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>HISTORY_DATA</p>
         */
        public Builder mode(String mode) {
            this.putQueryParameter("Mode", mode);
            this.mode = mode;
            return this;
        }

        /**
         * <p>The name of the report. This parameter is optional. If you do not specify this parameter or leave it empty, the server automatically generates a name in the cspm_report_&lt;13-digit millisecond timestamp&gt; format.</p>
         * 
         * <strong>example:</strong>
         * <p>CSPM AI intelligent report</p>
         */
        public Builder reportName(String reportName) {
            this.putQueryParameter("ReportName", reportName);
            this.reportName = reportName;
            return this;
        }

        /**
         * <p>The start time of the statistical scope for the report data. The value is a UNIX timestamp in milliseconds. This parameter is required and must be earlier than the value of EndTime. Otherwise, the system returns InvalidParam. This parameter is used to filter historical check data within the specified time range.</p>
         * 
         * <strong>example:</strong>
         * <p>1778573600000</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The reserved parameter. The server in the current version does not consume this parameter. Specifying this parameter does not take effect.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-task-id</p>
         */
        public Builder taskId(String taskId) {
            this.putQueryParameter("TaskId", taskId);
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>The list of cloud vendors covered by the report. This parameter is required and cannot be an empty list. Otherwise, the system returns InvalidParam. Representative valid values:</p>
         * <ul>
         * <li><strong>ALIYUN</strong>: Alibaba Cloud</li>
         * <li><strong>TENCENT</strong>: Tencent Cloud</li>
         * <li><strong>HUAWEICLOUD</strong>: Huawei Cloud</li>
         * <li><strong>MICROSOFT</strong>: Azure</li>
         * <li><strong>AWS</strong>: Amazon Web Services (AWS)
         * The backend does not perform closed enumeration validation on the values. Other vendor identifiers are subject to the actual support of the server.</li>
         * </ul>
         */
        public Builder vendors(java.util.List<String> vendors) {
            this.putQueryParameter("Vendors", vendors);
            this.vendors = vendors;
            return this;
        }

        @Override
        public SubmitCspmAiReportRequest build() {
            return new SubmitCspmAiReportRequest(this);
        } 

    } 

}
