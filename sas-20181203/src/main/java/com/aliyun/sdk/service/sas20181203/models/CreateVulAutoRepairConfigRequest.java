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
 * {@link CreateVulAutoRepairConfigRequest} extends {@link RequestModel}
 *
 * <p>CreateVulAutoRepairConfigRequest</p>
 */
public class CreateVulAutoRepairConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Reason")
    private String reason;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    @com.aliyun.core.annotation.Validation(required = true)
    private String type;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VulAutoRepairConfigList")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<VulAutoRepairConfigList> vulAutoRepairConfigList;

    private CreateVulAutoRepairConfigRequest(Builder builder) {
        super(builder);
        this.reason = builder.reason;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.type = builder.type;
        this.vulAutoRepairConfigList = builder.vulAutoRepairConfigList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateVulAutoRepairConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return reason
     */
    public String getReason() {
        return this.reason;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return vulAutoRepairConfigList
     */
    public java.util.List<VulAutoRepairConfigList> getVulAutoRepairConfigList() {
        return this.vulAutoRepairConfigList;
    }

    public static final class Builder extends Request.Builder<CreateVulAutoRepairConfigRequest, Builder> {
        private String reason; 
        private Long resourceDirectoryAccountId; 
        private String type; 
        private java.util.List<VulAutoRepairConfigList> vulAutoRepairConfigList; 

        private Builder() {
            super();
        } 

        private Builder(CreateVulAutoRepairConfigRequest request) {
            super(request);
            this.reason = request.reason;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.type = request.type;
            this.vulAutoRepairConfigList = request.vulAutoRepairConfigList;
        } 

        /**
         * <p>The reason for adding the auto-fixable vulnerability.</p>
         * 
         * <strong>example:</strong>
         * <p>TestAutoRepair</p>
         */
        public Builder reason(String reason) {
            this.putQueryParameter("Reason", reason);
            this.reason = reason;
            return this;
        }

        /**
         * <p>The ID of the member accounts (Alibaba Cloud account) in the resource folder.</p>
         * <blockquote>
         * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The vulnerability type. Valid values:</p>
         * <ul>
         * <li><strong>cve</strong>: Linux software vulnerability</li>
         * <li><strong>sys</strong>: Windows system vulnerability</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cve</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        /**
         * <p>The list of vulnerabilities that can be automatically fixed.</p>
         * <p>This parameter is required.</p>
         */
        public Builder vulAutoRepairConfigList(java.util.List<VulAutoRepairConfigList> vulAutoRepairConfigList) {
            this.putQueryParameter("VulAutoRepairConfigList", vulAutoRepairConfigList);
            this.vulAutoRepairConfigList = vulAutoRepairConfigList;
            return this;
        }

        @Override
        public CreateVulAutoRepairConfigRequest build() {
            return new CreateVulAutoRepairConfigRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateVulAutoRepairConfigRequest} extends {@link TeaModel}
     *
     * <p>CreateVulAutoRepairConfigRequest</p>
     */
    public static class VulAutoRepairConfigList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AliasName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String aliasName;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        private VulAutoRepairConfigList(Builder builder) {
            this.aliasName = builder.aliasName;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VulAutoRepairConfigList create() {
            return builder().build();
        }

        /**
         * @return aliasName
         */
        public String getAliasName() {
            return this.aliasName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String aliasName; 
            private String name; 

            private Builder() {
            } 

            private Builder(VulAutoRepairConfigList model) {
                this.aliasName = model.aliasName;
                this.name = model.name;
            } 

            /**
             * <p>The alias of the vulnerability.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>CVE-2018-25032:zlib 1.2.11 memory corruption</p>
             */
            public Builder aliasName(String aliasName) {
                this.aliasName = aliasName;
                return this;
            }

            /**
             * <p>The name of the vulnerability.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>anolisos:8.4:ANSA-2022:0001</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public VulAutoRepairConfigList build() {
                return new VulAutoRepairConfigList(this);
            } 

        } 

    }
}
