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
 * {@link UpdateEnumDimTableRequest} extends {@link RequestModel}
 *
 * <p>UpdateEnumDimTableRequest</p>
 */
public class UpdateEnumDimTableRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Command")
    @com.aliyun.core.annotation.Validation(required = true)
    private Command command;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long modelId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpTenantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long opTenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpUserId")
    private String opUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long projectId;

    private UpdateEnumDimTableRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.command = builder.command;
        this.modelId = builder.modelId;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.projectId = builder.projectId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateEnumDimTableRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return command
     */
    public Command getCommand() {
        return this.command;
    }

    /**
     * @return modelId
     */
    public Long getModelId() {
        return this.modelId;
    }

    /**
     * @return opTenantId
     */
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    /**
     * @return opUserId
     */
    public String getOpUserId() {
        return this.opUserId;
    }

    /**
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    public static final class Builder extends Request.Builder<UpdateEnumDimTableRequest, Builder> {
        private String regionId; 
        private Command command; 
        private Long modelId; 
        private Long opTenantId; 
        private String opUserId; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateEnumDimTableRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.command = request.command;
            this.modelId = request.modelId;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
            this.projectId = request.projectId;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Required. Pass this parameter as a JSON object. Specify at least one field to be modified. Fields that are not passed retain their original values. Example: {&quot;EnumValues&quot;:[{&quot;Value&quot;:&quot;1&quot;,&quot;Description&quot;:&quot;Valid&quot;},{&quot;Value&quot;:&quot;0&quot;,&quot;Description&quot;:&quot;Invalid&quot;}]}. Replace the IDs, names, and expressions in the example with actual values.</p>
         * <p>This parameter is required.</p>
         */
        public Builder command(Command command) {
            String commandShrink = shrink(command, "Command", "json");
            this.putBodyParameter("Command", commandShrink);
            this.command = command;
            return this;
        }

        /**
         * <p>Required. The ModelId of the enumeration dimension table. You can obtain this value from the DIM row in the response of CreateDimTable or ListLogicalTables. This parameter is only applicable to ENUM_DIM.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223501</p>
         */
        public Builder modelId(Long modelId) {
            this.putQueryParameter("ModelId", modelId);
            this.modelId = modelId;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opTenantId(Long opTenantId) {
            this.putQueryParameter("OpTenantId", opTenantId);
            this.opTenantId = opTenantId;
            return this;
        }

        /**
         * <p>The operator user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opUserId(String opUserId) {
            this.putQueryParameter("OpUserId", opUserId);
            this.opUserId = opUserId;
            return this;
        }

        /**
         * <p>Required. The positive integer ID of the target project. In basic mode, operations are performed in the production environment. In standard mode, operations are performed in the development environment. You do not need to pass the Env parameter.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        public Builder projectId(Long projectId) {
            this.putQueryParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        @Override
        public UpdateEnumDimTableRequest build() {
            return new UpdateEnumDimTableRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateEnumDimTableRequest} extends {@link TeaModel}
     *
     * <p>UpdateEnumDimTableRequest</p>
     */
    public static class EnumValues extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        @com.aliyun.core.annotation.Validation(required = true)
        private String description;

        @com.aliyun.core.annotation.NameInMap("Value")
        @com.aliyun.core.annotation.Validation(required = true)
        private String value;

        private EnumValues(Builder builder) {
            this.description = builder.description;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EnumValues create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String description; 
            private String value; 

            private Builder() {
            } 

            private Builder(EnumValues model) {
                this.description = model.description;
                this.value = model.value;
            } 

            /**
             * <p>Required. The non-empty business meaning of the current enumeration value, such as &quot;Paid&quot;. Fill this in separately from the description of the dimension itself.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Value A</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Required. A non-empty and unique string for the enumeration value, such as &quot;1&quot;. When updating the description of an existing value, retain the original Value.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>A</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public EnumValues build() {
                return new EnumValues(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateEnumDimTableRequest} extends {@link TeaModel}
     *
     * <p>UpdateEnumDimTableRequest</p>
     */
    public static class Command extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DisplayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("EnumValues")
        private java.util.List<EnumValues> enumValues;

        private Command(Builder builder) {
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.enumValues = builder.enumValues;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Command create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return enumValues
         */
        public java.util.List<EnumValues> getEnumValues() {
            return this.enumValues;
        }

        public static final class Builder {
            private String description; 
            private String displayName; 
            private java.util.List<EnumValues> enumValues; 

            private Builder() {
            } 

            private Builder(Command model) {
                this.description = model.description;
                this.displayName = model.displayName;
                this.enumValues = model.enumValues;
            } 

            /**
             * <p>Optional. The business meaning. If omitted, the current description is retained. You can pass an empty string to clear it. Maximum length: 1,000 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0a update</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Optional. The new Chinese name. If you only modify the Chinese name, you must still retain other required parameters. Maximum length: 128 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>更新c21c3ac0ae</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Optional. If omitted, the original values are retained. If passed, it must be non-empty and contain all values to be retained. Values not listed will be removed. Each item contains Value and Description, for example, [{&quot;Value&quot;:&quot;1&quot;,&quot;Description&quot;:&quot;Valid&quot;}].</p>
             */
            public Builder enumValues(java.util.List<EnumValues> enumValues) {
                this.enumValues = enumValues;
                return this;
            }

            public Command build() {
                return new Command(this);
            } 

        } 

    }
}
