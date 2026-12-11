// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.paistudio20220112.models;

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
 * {@link GetQuotaWorkloadDiagnosisRequest} extends {@link RequestModel}
 *
 * <p>GetQuotaWorkloadDiagnosisRequest</p>
 */
public class GetQuotaWorkloadDiagnosisRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("QuotaId")
    private String quotaId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("WorkloadId")
    private String workloadId;

    private GetQuotaWorkloadDiagnosisRequest(Builder builder) {
        super(builder);
        this.quotaId = builder.quotaId;
        this.workloadId = builder.workloadId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetQuotaWorkloadDiagnosisRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return quotaId
     */
    public String getQuotaId() {
        return this.quotaId;
    }

    /**
     * @return workloadId
     */
    public String getWorkloadId() {
        return this.workloadId;
    }

    public static final class Builder extends Request.Builder<GetQuotaWorkloadDiagnosisRequest, Builder> {
        private String quotaId; 
        private String workloadId; 

        private Builder() {
            super();
        } 

        private Builder(GetQuotaWorkloadDiagnosisRequest request) {
            super(request);
            this.quotaId = request.quotaId;
            this.workloadId = request.workloadId;
        } 

        /**
         * <p>The ID of the resource quota.</p>
         * 
         * <strong>example:</strong>
         * <p>quotad2kd8ljpsno</p>
         */
        public Builder quotaId(String quotaId) {
            this.putPathParameter("QuotaId", quotaId);
            this.quotaId = quotaId;
            return this;
        }

        /**
         * <p>The workload ID.</p>
         * 
         * <strong>example:</strong>
         * <p>dlc1234545656</p>
         */
        public Builder workloadId(String workloadId) {
            this.putPathParameter("WorkloadId", workloadId);
            this.workloadId = workloadId;
            return this;
        }

        @Override
        public GetQuotaWorkloadDiagnosisRequest build() {
            return new GetQuotaWorkloadDiagnosisRequest(this);
        } 

    } 

}
