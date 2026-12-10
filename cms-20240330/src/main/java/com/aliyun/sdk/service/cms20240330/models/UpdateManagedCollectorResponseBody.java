// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link UpdateManagedCollectorResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateManagedCollectorResponseBody</p>
 */
public class UpdateManagedCollectorResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("collectorId")
    private String collectorId;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("revision")
    private Long revision;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("validation")
    private Validation validation;

    private UpdateManagedCollectorResponseBody(Builder builder) {
        this.collectorId = builder.collectorId;
        this.requestId = builder.requestId;
        this.revision = builder.revision;
        this.status = builder.status;
        this.validation = builder.validation;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateManagedCollectorResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return collectorId
     */
    public String getCollectorId() {
        return this.collectorId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return revision
     */
    public Long getRevision() {
        return this.revision;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return validation
     */
    public Validation getValidation() {
        return this.validation;
    }

    public static final class Builder {
        private String collectorId; 
        private String requestId; 
        private Long revision; 
        private String status; 
        private Validation validation; 

        private Builder() {
        } 

        private Builder(UpdateManagedCollectorResponseBody model) {
            this.collectorId = model.collectorId;
            this.requestId = model.requestId;
            this.revision = model.revision;
            this.status = model.status;
            this.validation = model.validation;
        } 

        /**
         * <p>托管 Collector 实例标识。创建接口返回该值；查询、修改和删除时使用同一实例标识。</p>
         * 
         * <strong>example:</strong>
         * <p>mc-0123456789abcdef0123456789abcdef</p>
         */
        public Builder collectorId(String collectorId) {
            this.collectorId = collectorId;
            return this;
        }

        /**
         * <p>本次请求的唯一标识，用于定位服务端请求和排查问题。</p>
         * 
         * <strong>example:</strong>
         * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>实例修订号，表示管控已受理的实例变更修订。修改时将查询得到的当前值传入 expectedVersion。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder revision(Long revision) {
            this.revision = revision;
            return this;
        }

        /**
         * <p>实例状态：Creating（创建中）、Running（运行中）、Updating（更新中）、Failed（失败）、Deleting（删除中）、Deleted（已删除）。操作受理后的状态不代表异步部署或清理已经完成。</p>
         * 
         * <strong>example:</strong>
         * <p>Updating</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>管控预检结果；仅 dryRun 请求返回，不启动 Collector。</p>
         */
        public Builder validation(Validation validation) {
            this.validation = validation;
            return this;
        }

        public UpdateManagedCollectorResponseBody build() {
            return new UpdateManagedCollectorResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link UpdateManagedCollectorResponseBody} extends {@link TeaModel}
     *
     * <p>UpdateManagedCollectorResponseBody</p>
     */
    public static class Validation extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("listenersChange")
        private Boolean listenersChange;

        @com.aliyun.core.annotation.NameInMap("podReplacement")
        private Boolean podReplacement;

        @com.aliyun.core.annotation.NameInMap("valid")
        private Boolean valid;

        private Validation(Builder builder) {
            this.listenersChange = builder.listenersChange;
            this.podReplacement = builder.podReplacement;
            this.valid = builder.valid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Validation create() {
            return builder().build();
        }

        /**
         * @return listenersChange
         */
        public Boolean getListenersChange() {
            return this.listenersChange;
        }

        /**
         * @return podReplacement
         */
        public Boolean getPodReplacement() {
            return this.podReplacement;
        }

        /**
         * @return valid
         */
        public Boolean getValid() {
            return this.valid;
        }

        public static final class Builder {
            private Boolean listenersChange; 
            private Boolean podReplacement; 
            private Boolean valid; 

            private Builder() {
            } 

            private Builder(Validation model) {
                this.listenersChange = model.listenersChange;
                this.podReplacement = model.podReplacement;
                this.valid = model.valid;
            } 

            /**
             * <p>本次变更是否涉及私网接收协议的监听调整。true 表示需要调整，false 表示不需要。</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder listenersChange(Boolean listenersChange) {
                this.listenersChange = listenersChange;
                return this;
            }

            /**
             * <p>本次变更是否涉及工作负载替换。true 表示需要替换，false 表示不需要。</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder podReplacement(Boolean podReplacement) {
                this.podReplacement = podReplacement;
                return this;
            }

            /**
             * <p>本次管控预检是否通过。true 表示通过；预检不启动 Collector，也不替代目标开源版本运行后的配置兼容性验证。</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder valid(Boolean valid) {
                this.valid = valid;
                return this;
            }

            public Validation build() {
                return new Validation(this);
            } 

        } 

    }
}
