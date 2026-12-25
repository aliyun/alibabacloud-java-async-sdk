// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link ListEnabledExtensionsForProjectResponseBody} extends {@link TeaModel}
 *
 * <p>ListEnabledExtensionsForProjectResponseBody</p>
 */
public class ListEnabledExtensionsForProjectResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Extensions")
    private java.util.List<Extensions> extensions;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListEnabledExtensionsForProjectResponseBody(Builder builder) {
        this.extensions = builder.extensions;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListEnabledExtensionsForProjectResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return extensions
     */
    public java.util.List<Extensions> getExtensions() {
        return this.extensions;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Extensions> extensions; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListEnabledExtensionsForProjectResponseBody model) {
            this.extensions = model.extensions;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of extensions that take effect under the specified conditions. An empty array is returned if no matches are found.</p>
         */
        public Builder extensions(java.util.List<Extensions> extensions) {
            this.extensions = extensions;
            return this;
        }

        /**
         * <p>The unique identifier of the request. Provide this value when troubleshooting issues.</p>
         * 
         * <strong>example:</strong>
         * <p>4BFA702A-9F6B-4ACF-81B5-0E6EF10EE825</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListEnabledExtensionsForProjectResponseBody build() {
            return new ListEnabledExtensionsForProjectResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListEnabledExtensionsForProjectResponseBody} extends {@link TeaModel}
     *
     * <p>ListEnabledExtensionsForProjectResponseBody</p>
     */
    public static class Extensions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateUser")
        private String createUser;

        @com.aliyun.core.annotation.NameInMap("ExtensionCode")
        private String extensionCode;

        @com.aliyun.core.annotation.NameInMap("ExtensionDesc")
        private String extensionDesc;

        @com.aliyun.core.annotation.NameInMap("ExtensionName")
        private String extensionName;

        @com.aliyun.core.annotation.NameInMap("ModifyUser")
        private String modifyUser;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("ParameterSetting")
        private String parameterSetting;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        private Extensions(Builder builder) {
            this.createUser = builder.createUser;
            this.extensionCode = builder.extensionCode;
            this.extensionDesc = builder.extensionDesc;
            this.extensionName = builder.extensionName;
            this.modifyUser = builder.modifyUser;
            this.owner = builder.owner;
            this.parameterSetting = builder.parameterSetting;
            this.tenantId = builder.tenantId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Extensions create() {
            return builder().build();
        }

        /**
         * @return createUser
         */
        public String getCreateUser() {
            return this.createUser;
        }

        /**
         * @return extensionCode
         */
        public String getExtensionCode() {
            return this.extensionCode;
        }

        /**
         * @return extensionDesc
         */
        public String getExtensionDesc() {
            return this.extensionDesc;
        }

        /**
         * @return extensionName
         */
        public String getExtensionName() {
            return this.extensionName;
        }

        /**
         * @return modifyUser
         */
        public String getModifyUser() {
            return this.modifyUser;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return parameterSetting
         */
        public String getParameterSetting() {
            return this.parameterSetting;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        public static final class Builder {
            private String createUser; 
            private String extensionCode; 
            private String extensionDesc; 
            private String extensionName; 
            private String modifyUser; 
            private String owner; 
            private String parameterSetting; 
            private Long tenantId; 

            private Builder() {
            } 

            private Builder(Extensions model) {
                this.createUser = model.createUser;
                this.extensionCode = model.extensionCode;
                this.extensionDesc = model.extensionDesc;
                this.extensionName = model.extensionName;
                this.modifyUser = model.modifyUser;
                this.owner = model.owner;
                this.parameterSetting = model.parameterSetting;
                this.tenantId = model.tenantId;
            } 

            /**
             * <p>The ID of the user who created the extension.</p>
             * 
             * <strong>example:</strong>
             * <p>21323672****5500</p>
             */
            public Builder createUser(String createUser) {
                this.createUser = createUser;
                return this;
            }

            /**
             * <p>The unique code of the extension. You can use this value to verify the query results after enabling or disabling the extension.</p>
             * 
             * <strong>example:</strong>
             * <p>a12bc3456789426e9f013ab456789def</p>
             */
            public Builder extensionCode(String extensionCode) {
                this.extensionCode = extensionCode;
                return this;
            }

            /**
             * <p>The description of the extension.</p>
             * 
             * <strong>example:</strong>
             * <p>Checks whether the code complies with team specifications before submitting an SQL file</p>
             */
            public Builder extensionDesc(String extensionDesc) {
                this.extensionDesc = extensionDesc;
                return this;
            }

            /**
             * <p>The name of the extension.</p>
             * 
             * <strong>example:</strong>
             * <p>SQL submission specification check</p>
             */
            public Builder extensionName(String extensionName) {
                this.extensionName = extensionName;
                return this;
            }

            /**
             * <p>The ID of the user who last modified the extension. This field may not be returned if the modifier information is not provided.</p>
             * 
             * <strong>example:</strong>
             * <p>21323672****5501</p>
             */
            public Builder modifyUser(String modifyUser) {
                this.modifyUser = modifyUser;
                return this;
            }

            /**
             * <p>The user ID of the extension owner.</p>
             * 
             * <strong>example:</strong>
             * <p>21323672****5500</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The parameter settings of the extension. This field may be absent when querying extensions that apply to an event. To view the settings, call the GetExtension operation.</p>
             * 
             * <strong>example:</strong>
             * <p>extension.project.disabled=123458</p>
             */
            public Builder parameterSetting(String parameterSetting) {
                this.parameterSetting = parameterSetting;
                return this;
            }

            /**
             * <p>The ID of the tenant to which the extension belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>123456789012345</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            public Extensions build() {
                return new Extensions(this);
            } 

        } 

    }
}
