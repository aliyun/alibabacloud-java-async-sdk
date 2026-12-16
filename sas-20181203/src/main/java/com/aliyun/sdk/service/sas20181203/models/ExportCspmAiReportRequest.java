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
 * {@link ExportCspmAiReportRequest} extends {@link RequestModel}
 *
 * <p>ExportCspmAiReportRequest</p>
 */
public class ExportCspmAiReportRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Force")
    private Boolean force;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IdempotentKey")
    private String idempotentKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String reportId;

    private ExportCspmAiReportRequest(Builder builder) {
        super(builder);
        this.force = builder.force;
        this.idempotentKey = builder.idempotentKey;
        this.reportId = builder.reportId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExportCspmAiReportRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return force
     */
    public Boolean getForce() {
        return this.force;
    }

    /**
     * @return idempotentKey
     */
    public String getIdempotentKey() {
        return this.idempotentKey;
    }

    /**
     * @return reportId
     */
    public String getReportId() {
        return this.reportId;
    }

    public static final class Builder extends Request.Builder<ExportCspmAiReportRequest, Builder> {
        private Boolean force; 
        private String idempotentKey; 
        private String reportId; 

        private Builder() {
            super();
        } 

        private Builder(ExportCspmAiReportRequest request) {
            super(request);
            this.force = request.force;
            this.idempotentKey = request.idempotentKey;
            this.reportId = request.reportId;
        } 

        /**
         * <p><strong>Specifies whether to forcibly re-export.</strong> Default value: <code>false</code>.</p>
         */
        public Builder force(Boolean force) {
            this.putQueryParameter("Force", force);
            this.force = force;
            return this;
        }

        /**
         * <p><strong>The idempotency key.</strong></p>
         * 
         * <strong>example:</strong>
         * <p>export-rpt-202605190001-001</p>
         */
        public Builder idempotentKey(String idempotentKey) {
            this.putQueryParameter("IdempotentKey", idempotentKey);
            this.idempotentKey = idempotentKey;
            return this;
        }

        /**
         * <p><strong>The CSPM AI report task ID.</strong></p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>rpt_202605190001</p>
         */
        public Builder reportId(String reportId) {
            this.putQueryParameter("ReportId", reportId);
            this.reportId = reportId;
            return this;
        }

        @Override
        public ExportCspmAiReportRequest build() {
            return new ExportCspmAiReportRequest(this);
        } 

    } 

}
