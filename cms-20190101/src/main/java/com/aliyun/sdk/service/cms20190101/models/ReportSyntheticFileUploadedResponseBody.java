// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20190101.models;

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
 * {@link ReportSyntheticFileUploadedResponseBody} extends {@link TeaModel}
 *
 * <p>ReportSyntheticFileUploadedResponseBody</p>
 */
public class ReportSyntheticFileUploadedResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("FileReportResult")
    private Boolean fileReportResult;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ReportSyntheticFileUploadedResponseBody(Builder builder) {
        this.fileReportResult = builder.fileReportResult;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ReportSyntheticFileUploadedResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return fileReportResult
     */
    public Boolean getFileReportResult() {
        return this.fileReportResult;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Boolean fileReportResult; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ReportSyntheticFileUploadedResponseBody model) {
            this.fileReportResult = model.fileReportResult;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The report result of the site monitoring CA certificate file. A value of <code>true</code> indicates that the uploaded file passed the check and was transferred and registered. A value of <code>false</code> indicates that the file check, transfer, or registration failed.</p>
         */
        public Builder fileReportResult(Boolean fileReportResult) {
            this.fileReportResult = fileReportResult;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>5C772A91-3F6E-4D2B-8AE7-49C196027F33</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ReportSyntheticFileUploadedResponseBody build() {
            return new ReportSyntheticFileUploadedResponseBody(this);
        } 

    } 

}
