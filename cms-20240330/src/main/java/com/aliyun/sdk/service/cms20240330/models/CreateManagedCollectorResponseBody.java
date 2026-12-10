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
 * {@link CreateManagedCollectorResponseBody} extends {@link TeaModel}
 *
 * <p>CreateManagedCollectorResponseBody</p>
 */
public class CreateManagedCollectorResponseBody extends TeaModel {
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

    private CreateManagedCollectorResponseBody(Builder builder) {
        this.collectorId = builder.collectorId;
        this.requestId = builder.requestId;
        this.revision = builder.revision;
        this.status = builder.status;
        this.validation = builder.validation;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateManagedCollectorResponseBody create() {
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

        private Builder(CreateManagedCollectorResponseBody model) {
            this.collectorId = model.collectorId;
            this.requestId = model.requestId;
            this.revision = model.revision;
            this.status = model.status;
            this.validation = model.validation;
        } 

        /**
         * <p>The instance identity of the managed Collector. This value is returned by the create operation. Use the same instance identity for query, update, and delete operations.</p>
         * 
         * <strong>example:</strong>
         * <p>mc-0123456789abcdef0123456789abcdef</p>
         */
        public Builder collectorId(String collectorId) {
            this.collectorId = collectorId;
            return this;
        }

        /**
         * <p>The unique identifier of the request. This ID is used to locate server-side requests and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The revision number of the instance, which indicates the instance change revision accepted by the control plane. When you update the instance, pass the current value obtained from the query operation to expectedVersion.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder revision(Long revision) {
            this.revision = revision;
            return this;
        }

        /**
         * <p>Instance status of the instance. Valid values: Creating, Running, Updating, Failed, Deleting, and Deleted. Instance status after an operation is accepted does not indicate that the asynchronous deployment or cleanup is complete.</p>
         * 
         * <strong>example:</strong>
         * <p>Creating</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The control plane dry run result. This parameter is returned only for dry run requests and does not start the Collector.</p>
         */
        public Builder validation(Validation validation) {
            this.validation = validation;
            return this;
        }

        public CreateManagedCollectorResponseBody build() {
            return new CreateManagedCollectorResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateManagedCollectorResponseBody} extends {@link TeaModel}
     *
     * <p>CreateManagedCollectorResponseBody</p>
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
             * <p>Indicates whether this change involves listener adjustments for the private network receiver protocols. Valid values:</p>
             * <ul>
             * <li>true: Adjustment is required.</li>
             * <li>false: Adjustment is not required.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder listenersChange(Boolean listenersChange) {
                this.listenersChange = listenersChange;
                return this;
            }

            /**
             * <p>Indicates whether this change involves workload replacement. Valid values:</p>
             * <ul>
             * <li>true: Replacement is required.</li>
             * <li>false: Replacement is not required.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder podReplacement(Boolean podReplacement) {
                this.podReplacement = podReplacement;
                return this;
            }

            /**
             * <p>Indicates whether the control plane dry run is passed. A value of true indicates that the dry run is passed. The dry run does not start the Collector and does not replace the configuration compatibility verification after the target open source version is run.</p>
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
