// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.esa20240910.models;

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
 * {@link ReDoRoutineBuildResponseBody} extends {@link TeaModel}
 *
 * <p>ReDoRoutineBuildResponseBody</p>
 */
public class ReDoRoutineBuildResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PipeLineRunId")
    private Long pipeLineRunId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RoutineBuildId")
    private Long routineBuildId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    private ReDoRoutineBuildResponseBody(Builder builder) {
        this.pipeLineRunId = builder.pipeLineRunId;
        this.requestId = builder.requestId;
        this.routineBuildId = builder.routineBuildId;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ReDoRoutineBuildResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return pipeLineRunId
     */
    public Long getPipeLineRunId() {
        return this.pipeLineRunId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return routineBuildId
     */
    public Long getRoutineBuildId() {
        return this.routineBuildId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder {
        private Long pipeLineRunId; 
        private String requestId; 
        private Long routineBuildId; 
        private String status; 

        private Builder() {
        } 

        private Builder(ReDoRoutineBuildResponseBody model) {
            this.pipeLineRunId = model.pipeLineRunId;
            this.requestId = model.requestId;
            this.routineBuildId = model.routineBuildId;
            this.status = model.status;
        } 

        /**
         * <p>The ID of the build task in Yunxiao.</p>
         * 
         * <strong>example:</strong>
         * <p>70</p>
         */
        public Builder pipeLineRunId(Long pipeLineRunId) {
            this.pipeLineRunId = pipeLineRunId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>F8AA0364-0FDB-4AD5-AC74-D69FAB8924ED</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the ER build task.</p>
         * 
         * <strong>example:</strong>
         * <p>156773519472872</p>
         */
        public Builder routineBuildId(Long routineBuildId) {
            this.routineBuildId = routineBuildId;
            return this;
        }

        /**
         * <p>The status of the build task.</p>
         * 
         * <strong>example:</strong>
         * <p>pending</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public ReDoRoutineBuildResponseBody build() {
            return new ReDoRoutineBuildResponseBody(this);
        } 

    } 

}
