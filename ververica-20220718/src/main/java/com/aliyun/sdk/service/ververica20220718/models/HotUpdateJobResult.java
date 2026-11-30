// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link HotUpdateJobResult} extends {@link TeaModel}
 *
 * <p>HotUpdateJobResult</p>
 */
public class HotUpdateJobResult extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("hotUpdateParams")
    private HotUpdateJobParams hotUpdateParams;

    @com.aliyun.core.annotation.NameInMap("jobHotUpdateId")
    private String jobHotUpdateId;

    @com.aliyun.core.annotation.NameInMap("jobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("status")
    private HotUpdateJobStatus status;

    @com.aliyun.core.annotation.NameInMap("targetResourceSetting")
    private BriefResourceSetting targetResourceSetting;

    private HotUpdateJobResult(Builder builder) {
        this.hotUpdateParams = builder.hotUpdateParams;
        this.jobHotUpdateId = builder.jobHotUpdateId;
        this.jobId = builder.jobId;
        this.status = builder.status;
        this.targetResourceSetting = builder.targetResourceSetting;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static HotUpdateJobResult create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return hotUpdateParams
     */
    public HotUpdateJobParams getHotUpdateParams() {
        return this.hotUpdateParams;
    }

    /**
     * @return jobHotUpdateId
     */
    public String getJobHotUpdateId() {
        return this.jobHotUpdateId;
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return status
     */
    public HotUpdateJobStatus getStatus() {
        return this.status;
    }

    /**
     * @return targetResourceSetting
     */
    public BriefResourceSetting getTargetResourceSetting() {
        return this.targetResourceSetting;
    }

    public static final class Builder {
        private HotUpdateJobParams hotUpdateParams; 
        private String jobHotUpdateId; 
        private String jobId; 
        private HotUpdateJobStatus status; 
        private BriefResourceSetting targetResourceSetting; 

        private Builder() {
        } 

        private Builder(HotUpdateJobResult model) {
            this.hotUpdateParams = model.hotUpdateParams;
            this.jobHotUpdateId = model.jobHotUpdateId;
            this.jobId = model.jobId;
            this.status = model.status;
            this.targetResourceSetting = model.targetResourceSetting;
        } 

        /**
         * <p>The hot update parameters.</p>
         */
        public Builder hotUpdateParams(HotUpdateJobParams hotUpdateParams) {
            this.hotUpdateParams = hotUpdateParams;
            return this;
        }

        /**
         * <p>The hot update ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123hashd****</p>
         */
        public Builder jobHotUpdateId(String jobHotUpdateId) {
            this.jobHotUpdateId = jobHotUpdateId;
            return this;
        }

        /**
         * <p>The job instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>5af678c0-7db0-4650-94c2-d2604f0a****</p>
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The hot update status.</p>
         */
        public Builder status(HotUpdateJobStatus status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The target job resource configuration.</p>
         */
        public Builder targetResourceSetting(BriefResourceSetting targetResourceSetting) {
            this.targetResourceSetting = targetResourceSetting;
            return this;
        }

        public HotUpdateJobResult build() {
            return new HotUpdateJobResult(this);
        } 

    } 

}
