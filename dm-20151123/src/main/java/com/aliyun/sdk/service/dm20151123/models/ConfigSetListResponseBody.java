// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dm20151123.models;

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
 * {@link ConfigSetListResponseBody} extends {@link TeaModel}
 *
 * <p>ConfigSetListResponseBody</p>
 */
public class ConfigSetListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ConfigSets")
    private java.util.List<ConfigSets> configSets;

    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.NameInMap("HasMore")
    private Boolean hasMore;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCounts")
    private Integer totalCounts;

    private ConfigSetListResponseBody(Builder builder) {
        this.configSets = builder.configSets;
        this.currentPage = builder.currentPage;
        this.hasMore = builder.hasMore;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCounts = builder.totalCounts;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ConfigSetListResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return configSets
     */
    public java.util.List<ConfigSets> getConfigSets() {
        return this.configSets;
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return hasMore
     */
    public Boolean getHasMore() {
        return this.hasMore;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCounts
     */
    public Integer getTotalCounts() {
        return this.totalCounts;
    }

    public static final class Builder {
        private java.util.List<ConfigSets> configSets; 
        private Integer currentPage; 
        private Boolean hasMore; 
        private Integer pageSize; 
        private String requestId; 
        private Integer totalCounts; 

        private Builder() {
        } 

        private Builder(ConfigSetListResponseBody model) {
            this.configSets = model.configSets;
            this.currentPage = model.currentPage;
            this.hasMore = model.hasMore;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCounts = model.totalCounts;
        } 

        /**
         * <p>The list of configuration sets.</p>
         */
        public Builder configSets(java.util.List<ConfigSets> configSets) {
            this.configSets = configSets;
            return this;
        }

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>Indicates whether a next page exists.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder hasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>019FE96C-7299-5447-AAEA-AC5629849EEF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries that meet the request conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder totalCounts(Integer totalCounts) {
            this.totalCounts = totalCounts;
            return this;
        }

        public ConfigSetListResponseBody build() {
            return new ConfigSetListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ConfigSetListResponseBody} extends {@link TeaModel}
     *
     * <p>ConfigSetListResponseBody</p>
     */
    public static class IpPool extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("IpPoolId")
        private String ipPoolId;

        @com.aliyun.core.annotation.NameInMap("IpPoolName")
        private String ipPoolName;

        private IpPool(Builder builder) {
            this.ipPoolId = builder.ipPoolId;
            this.ipPoolName = builder.ipPoolName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IpPool create() {
            return builder().build();
        }

        /**
         * @return ipPoolId
         */
        public String getIpPoolId() {
            return this.ipPoolId;
        }

        /**
         * @return ipPoolName
         */
        public String getIpPoolName() {
            return this.ipPoolName;
        }

        public static final class Builder {
            private String ipPoolId; 
            private String ipPoolName; 

            private Builder() {
            } 

            private Builder(IpPool model) {
                this.ipPoolId = model.ipPoolId;
                this.ipPoolName = model.ipPoolName;
            } 

            /**
             * <p>The ID of the associated IP pool.</p>
             * 
             * <strong>example:</strong>
             * <p>55xxxcff-ff22-4c00-854b-8997xxxxxx3a</p>
             */
            public Builder ipPoolId(String ipPoolId) {
                this.ipPoolId = ipPoolId;
                return this;
            }

            /**
             * <p>The name of the associated IP pool.</p>
             * 
             * <strong>example:</strong>
             * <p>demo-ip-pool</p>
             */
            public Builder ipPoolName(String ipPoolName) {
                this.ipPoolName = ipPoolName;
                return this;
            }

            public IpPool build() {
                return new IpPool(this);
            } 

        } 

    }
    /**
     * 
     * {@link ConfigSetListResponseBody} extends {@link TeaModel}
     *
     * <p>ConfigSetListResponseBody</p>
     */
    public static class ValidationOption extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("ForbiddenStatusList")
        private java.util.List<String> forbiddenStatusList;

        @com.aliyun.core.annotation.NameInMap("ForbiddenSubStatusList")
        private java.util.List<String> forbiddenSubStatusList;

        private ValidationOption(Builder builder) {
            this.enabled = builder.enabled;
            this.forbiddenStatusList = builder.forbiddenStatusList;
            this.forbiddenSubStatusList = builder.forbiddenSubStatusList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ValidationOption create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return forbiddenStatusList
         */
        public java.util.List<String> getForbiddenStatusList() {
            return this.forbiddenStatusList;
        }

        /**
         * @return forbiddenSubStatusList
         */
        public java.util.List<String> getForbiddenSubStatusList() {
            return this.forbiddenSubStatusList;
        }

        public static final class Builder {
            private Boolean enabled; 
            private java.util.List<String> forbiddenStatusList; 
            private java.util.List<String> forbiddenSubStatusList; 

            private Builder() {
            } 

            private Builder(ValidationOption model) {
                this.enabled = model.enabled;
                this.forbiddenStatusList = model.forbiddenStatusList;
                this.forbiddenSubStatusList = model.forbiddenSubStatusList;
            } 

            /**
             * <p>Specifies whether the address validation feature is enabled.</p>
             * <ul>
             * <li>true: Enabled. This corresponds to the BASIC_ONLY mode of the ValidateEmail operation.</li>
             * <li>false: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The list of primary recipient address validation statuses to block. Before sending, the system pre-validates the recipient address. Emails whose primary validation status matches a status in this list are rejected.</p>
             */
            public Builder forbiddenStatusList(java.util.List<String> forbiddenStatusList) {
                this.forbiddenStatusList = forbiddenStatusList;
                return this;
            }

            /**
             * <p>The list of secondary recipient address validation statuses to block. This provides finer-grained blocking control than primary statuses and takes effect as a union with ForbiddenStatusList. An email is blocked if its status matches any status in either list.</p>
             */
            public Builder forbiddenSubStatusList(java.util.List<String> forbiddenSubStatusList) {
                this.forbiddenSubStatusList = forbiddenSubStatusList;
                return this;
            }

            public ValidationOption build() {
                return new ValidationOption(this);
            } 

        } 

    }
    /**
     * 
     * {@link ConfigSetListResponseBody} extends {@link TeaModel}
     *
     * <p>ConfigSetListResponseBody</p>
     */
    public static class ConfigSets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("FromAddresses")
        private java.util.List<String> fromAddresses;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("IpPool")
        private IpPool ipPool;

        @com.aliyun.core.annotation.NameInMap("IsPublicChannelBackoff")
        private Boolean isPublicChannelBackoff;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("ValidationOption")
        private ValidationOption validationOption;

        private ConfigSets(Builder builder) {
            this.description = builder.description;
            this.fromAddresses = builder.fromAddresses;
            this.id = builder.id;
            this.ipPool = builder.ipPool;
            this.isPublicChannelBackoff = builder.isPublicChannelBackoff;
            this.name = builder.name;
            this.validationOption = builder.validationOption;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConfigSets create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return fromAddresses
         */
        public java.util.List<String> getFromAddresses() {
            return this.fromAddresses;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return ipPool
         */
        public IpPool getIpPool() {
            return this.ipPool;
        }

        /**
         * @return isPublicChannelBackoff
         */
        public Boolean getIsPublicChannelBackoff() {
            return this.isPublicChannelBackoff;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return validationOption
         */
        public ValidationOption getValidationOption() {
            return this.validationOption;
        }

        public static final class Builder {
            private String description; 
            private java.util.List<String> fromAddresses; 
            private String id; 
            private IpPool ipPool; 
            private Boolean isPublicChannelBackoff; 
            private String name; 
            private ValidationOption validationOption; 

            private Builder() {
            } 

            private Builder(ConfigSets model) {
                this.description = model.description;
                this.fromAddresses = model.fromAddresses;
                this.id = model.id;
                this.ipPool = model.ipPool;
                this.isPublicChannelBackoff = model.isPublicChannelBackoff;
                this.name = model.name;
                this.validationOption = model.validationOption;
            } 

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>This is a sample configuration set</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The list of associated sender addresses.</p>
             */
            public Builder fromAddresses(java.util.List<String> fromAddresses) {
                this.fromAddresses = fromAddresses;
                return this;
            }

            /**
             * <p>The ID of the configuration set.</p>
             * 
             * <strong>example:</strong>
             * <p>a3xxxfee-f95e-459c-a15e-fd5xxxxxx1ba</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The IP pool.</p>
             */
            public Builder ipPool(IpPool ipPool) {
                this.ipPool = ipPool;
                return this;
            }

            /**
             * <p>Specifies whether to fall back to the public channel when an issue occurs with the associated dedicated IP pool.</p>
             * <ul>
             * <li>true (fallback): During each delivery, the system excludes dedicated IPs that are throttled or blocklisted by the destination mailbox provider and prioritizes other available IPs in the pool. If all IPs in the pool are throttled or blocklisted by the provider, the system automatically switches to the public channel to ensure delivery success. The system automatically resumes using dedicated IPs after the throttling or blocklisting is lifted.</li>
             * <li>false (no fallback): The system uses only the associated dedicated IP pool. If IPs in the pool are throttled or blocklisted, the system continues to use them, which may cause delivery failures or delays but ensures that the sender IP is always your dedicated IP.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isPublicChannelBackoff(Boolean isPublicChannelBackoff) {
                this.isPublicChannelBackoff = isPublicChannelBackoff;
                return this;
            }

            /**
             * <p>The name of the configuration set.</p>
             * 
             * <strong>example:</strong>
             * <p>demo-config</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The address validation feature options.</p>
             */
            public Builder validationOption(ValidationOption validationOption) {
                this.validationOption = validationOption;
                return this;
            }

            public ConfigSets build() {
                return new ConfigSets(this);
            } 

        } 

    }
}
