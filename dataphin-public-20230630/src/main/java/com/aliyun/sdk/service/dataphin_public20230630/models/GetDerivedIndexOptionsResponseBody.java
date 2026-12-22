// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link GetDerivedIndexOptionsResponseBody} extends {@link TeaModel}
 *
 * <p>GetDerivedIndexOptionsResponseBody</p>
 */
public class GetDerivedIndexOptionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetDerivedIndexOptionsResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDerivedIndexOptionsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetDerivedIndexOptionsResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The result code of the request. If the request fails, check this code together with Message to troubleshoot parameter, permission, or business validation errors.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The available options for creating a derived metric under the current atomic metric and statistical period.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code of the request. The business success depends on the Success field and the specific operation result.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The result message of the request. If the request fails, check this message together with Code and RequestId to locate the issue.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The trace ID of the request. Provide this value when troubleshooting API errors. Do not use it as a model ID or an asynchronous query credential.</p>
         * 
         * <strong>example:</strong>
         * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. If the value is false, check Code and Message. If the value is true, read Data.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetDerivedIndexOptionsResponseBody build() {
            return new GetDerivedIndexOptionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetDerivedIndexOptionsResponseBody} extends {@link TeaModel}
     *
     * <p>GetDerivedIndexOptionsResponseBody</p>
     */
    public static class BizConditions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BizConditionId")
        private Long bizConditionId;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private BizConditions(Builder builder) {
            this.bizConditionId = builder.bizConditionId;
            this.displayName = builder.displayName;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BizConditions create() {
            return builder().build();
        }

        /**
         * @return bizConditionId
         */
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private Long bizConditionId; 
            private String displayName; 
            private String name; 

            private Builder() {
            } 

            private Builder(BizConditions model) {
                this.bizConditionId = model.bizConditionId;
                this.displayName = model.displayName;
                this.name = model.name;
            } 

            /**
             * <p>The ID of the business condition in this group. Specify this value in BizConditionId of the corresponding Parents element.</p>
             * 
             * <strong>example:</strong>
             * <p>223532</p>
             */
            public Builder bizConditionId(Long bizConditionId) {
                this.bizConditionId = bizConditionId;
                return this;
            }

            /**
             * <p>The Chinese name of the business condition.</p>
             * 
             * <strong>example:</strong>
             * <p>Edit c21c3ac0ax</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The English name of the business condition.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0ax</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public BizConditions build() {
                return new BizConditions(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDerivedIndexOptionsResponseBody} extends {@link TeaModel}
     *
     * <p>GetDerivedIndexOptionsResponseBody</p>
     */
    public static class Paths extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("Role")
        private String role;

        @com.aliyun.core.annotation.NameInMap("RoleDisplayName")
        private String roleDisplayName;

        private Paths(Builder builder) {
            this.path = builder.path;
            this.role = builder.role;
            this.roleDisplayName = builder.roleDisplayName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Paths create() {
            return builder().build();
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return role
         */
        public String getRole() {
            return this.role;
        }

        /**
         * @return roleDisplayName
         */
        public String getRoleDisplayName() {
            return this.roleDisplayName;
        }

        public static final class Builder {
            private String path; 
            private String role; 
            private String roleDisplayName; 

            private Builder() {
            } 

            private Builder(Paths model) {
                this.path = model.path;
                this.role = model.role;
                this.roleDisplayName = model.roleDisplayName;
            } 

            /**
             * <p>The original value of the statistical path. Pass this value as is to the Path parameter of the corresponding source and dimension.</p>
             * 
             * <strong>example:</strong>
             * <p>fct_c21c3ac0af.dim_c21c3ac0an</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The English name of the dimension role. If the selected path has a role, pass this value as is to the Role parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>dim_c21c3ac0an</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            /**
             * <p>The Chinese name of the dimension role. This value is for display purposes only and cannot be used as the Role parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>Associated common dimension</p>
             */
            public Builder roleDisplayName(String roleDisplayName) {
                this.roleDisplayName = roleDisplayName;
                return this;
            }

            public Paths build() {
                return new Paths(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDerivedIndexOptionsResponseBody} extends {@link TeaModel}
     *
     * <p>GetDerivedIndexOptionsResponseBody</p>
     */
    public static class Dimensions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DisplayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private Long modelId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Paths")
        private java.util.List<Paths> paths;

        private Dimensions(Builder builder) {
            this.displayName = builder.displayName;
            this.modelId = builder.modelId;
            this.name = builder.name;
            this.paths = builder.paths;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Dimensions create() {
            return builder().build();
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return modelId
         */
        public Long getModelId() {
            return this.modelId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return paths
         */
        public java.util.List<Paths> getPaths() {
            return this.paths;
        }

        public static final class Builder {
            private String displayName; 
            private Long modelId; 
            private String name; 
            private java.util.List<Paths> paths; 

            private Builder() {
            } 

            private Builder(Dimensions model) {
                this.displayName = model.displayName;
                this.modelId = model.modelId;
                this.name = model.name;
                this.paths = model.paths;
            } 

            /**
             * <p>The Chinese name of the dimension.</p>
             * 
             * <strong>example:</strong>
             * <p>Joint debugging c21c3ac0an</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The model ID of the candidate dimension. Use this ID together with the selected path and role under this dimension.</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder modelId(Long modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The English name of the dimension.</p>
             * 
             * <strong>example:</strong>
             * <p>dim_c21c3ac0an</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The available statistical paths for this dimension. Select one record and use Path and Role as a group. Do not concatenate them manually or mix roles from different paths.</p>
             */
            public Builder paths(java.util.List<Paths> paths) {
                this.paths = paths;
                return this;
            }

            public Dimensions build() {
                return new Dimensions(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDerivedIndexOptionsResponseBody} extends {@link TeaModel}
     *
     * <p>GetDerivedIndexOptionsResponseBody</p>
     */
    public static class Parents extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AtomicIndexId")
        private Long atomicIndexId;

        @com.aliyun.core.annotation.NameInMap("BizConditions")
        private java.util.List<BizConditions> bizConditions;

        @com.aliyun.core.annotation.NameInMap("Dimensions")
        private java.util.List<Dimensions> dimensions;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private Parents(Builder builder) {
            this.atomicIndexId = builder.atomicIndexId;
            this.bizConditions = builder.bizConditions;
            this.dimensions = builder.dimensions;
            this.displayName = builder.displayName;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Parents create() {
            return builder().build();
        }

        /**
         * @return atomicIndexId
         */
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
        }

        /**
         * @return bizConditions
         */
        public java.util.List<BizConditions> getBizConditions() {
            return this.bizConditions;
        }

        /**
         * @return dimensions
         */
        public java.util.List<Dimensions> getDimensions() {
            return this.dimensions;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private Long atomicIndexId; 
            private java.util.List<BizConditions> bizConditions; 
            private java.util.List<Dimensions> dimensions; 
            private String displayName; 
            private String name; 

            private Builder() {
            } 

            private Builder(Parents model) {
                this.atomicIndexId = model.atomicIndexId;
                this.bizConditions = model.bizConditions;
                this.dimensions = model.dimensions;
                this.displayName = model.displayName;
                this.name = model.name;
            } 

            /**
             * <p>The ID of the source atomic metric in this group. Specify this value in Parents[].AtomicIndexId when creating or updating a derived metric. The source ID of a derived atomic metric may differ from the query input parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>223528</p>
             */
            public Builder atomicIndexId(Long atomicIndexId) {
                this.atomicIndexId = atomicIndexId;
                return this;
            }

            /**
             * <p>The available business conditions for this source. Select at most one condition when filtering is required. If the list is empty, omit BizConditionId for this source.</p>
             */
            public Builder bizConditions(java.util.List<BizConditions> bizConditions) {
                this.bizConditions = bizConditions;
                return this;
            }

            /**
             * <p>The available dimensions and statistical paths for this source. You do not need to select a dimension for full-table statistics. The dimensions and roles selected for each source must be consistent.</p>
             */
            public Builder dimensions(java.util.List<Dimensions> dimensions) {
                this.dimensions = dimensions;
                return this;
            }

            /**
             * <p>The Chinese name of the source atomic metric.</p>
             * 
             * <strong>example:</strong>
             * <p>Edit c21c3ac0aa</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The English name of the source atomic metric.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0aa</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Parents build() {
                return new Parents(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDerivedIndexOptionsResponseBody} extends {@link TeaModel}
     *
     * <p>GetDerivedIndexOptionsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Parents")
        private java.util.List<Parents> parents;

        private Data(Builder builder) {
            this.parents = builder.parents;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return parents
         */
        public java.util.List<Parents> getParents() {
            return this.parents;
        }

        public static final class Builder {
            private java.util.List<Parents> parents; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.parents = model.parents;
            } 

            /**
             * <p>The candidate items grouped by source atomic metric. A native atomic metric corresponds to itself. A derived atomic metric must be configured separately for each source. Do not reuse candidate items across sources.</p>
             */
            public Builder parents(java.util.List<Parents> parents) {
                this.parents = parents;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
