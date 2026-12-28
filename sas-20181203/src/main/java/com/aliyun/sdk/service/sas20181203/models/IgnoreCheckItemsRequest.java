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
 * {@link IgnoreCheckItemsRequest} extends {@link RequestModel}
 *
 * <p>IgnoreCheckItemsRequest</p>
 */
public class IgnoreCheckItemsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CheckAndRiskTypeList")
    private java.util.List<CheckAndRiskTypeList> checkAndRiskTypeList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CheckIds")
    private java.util.List<Long> checkIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ContainerItems")
    private java.util.List<ContainerItems> containerItems;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Reason")
    private String reason;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Source")
    private String source;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer type;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UuidList")
    private java.util.List<String> uuidList;

    private IgnoreCheckItemsRequest(Builder builder) {
        super(builder);
        this.checkAndRiskTypeList = builder.checkAndRiskTypeList;
        this.checkIds = builder.checkIds;
        this.containerItems = builder.containerItems;
        this.lang = builder.lang;
        this.reason = builder.reason;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.source = builder.source;
        this.type = builder.type;
        this.uuidList = builder.uuidList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static IgnoreCheckItemsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return checkAndRiskTypeList
     */
    public java.util.List<CheckAndRiskTypeList> getCheckAndRiskTypeList() {
        return this.checkAndRiskTypeList;
    }

    /**
     * @return checkIds
     */
    public java.util.List<Long> getCheckIds() {
        return this.checkIds;
    }

    /**
     * @return containerItems
     */
    public java.util.List<ContainerItems> getContainerItems() {
        return this.containerItems;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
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
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    /**
     * @return type
     */
    public Integer getType() {
        return this.type;
    }

    /**
     * @return uuidList
     */
    public java.util.List<String> getUuidList() {
        return this.uuidList;
    }

    public static final class Builder extends Request.Builder<IgnoreCheckItemsRequest, Builder> {
        private java.util.List<CheckAndRiskTypeList> checkAndRiskTypeList; 
        private java.util.List<Long> checkIds; 
        private java.util.List<ContainerItems> containerItems; 
        private String lang; 
        private String reason; 
        private Long resourceDirectoryAccountId; 
        private String source; 
        private Integer type; 
        private java.util.List<String> uuidList; 

        private Builder() {
            super();
        } 

        private Builder(IgnoreCheckItemsRequest request) {
            super(request);
            this.checkAndRiskTypeList = request.checkAndRiskTypeList;
            this.checkIds = request.checkIds;
            this.containerItems = request.containerItems;
            this.lang = request.lang;
            this.reason = request.reason;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.source = request.source;
            this.type = request.type;
            this.uuidList = request.uuidList;
        } 

        /**
         * <p>The list of check items to ignore. You must specify at least one of CheckIds and CheckAndRiskTypeList. If neither is specified, the service returns HcIllegalParameter (HTTP 400).</p>
         */
        public Builder checkAndRiskTypeList(java.util.List<CheckAndRiskTypeList> checkAndRiskTypeList) {
            this.putQueryParameter("CheckAndRiskTypeList", checkAndRiskTypeList);
            this.checkAndRiskTypeList = checkAndRiskTypeList;
            return this;
        }

        /**
         * <p>The list of check item IDs. You must specify at least one of CheckIds and CheckAndRiskTypeList. If neither is specified, the service returns HcIllegalParameter (HTTP 400).</p>
         */
        public Builder checkIds(java.util.List<Long> checkIds) {
            this.putQueryParameter("CheckIds", checkIds);
            this.checkIds = checkIds;
            return this;
        }

        /**
         * <p>The list of names of the containers to add to the whitelist.</p>
         */
        public Builder containerItems(java.util.List<ContainerItems> containerItems) {
            this.putQueryParameter("ContainerItems", containerItems);
            this.containerItems = containerItems;
            return this;
        }

        /**
         * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The reason for whitelisting.</p>
         * 
         * <strong>example:</strong>
         * <p>already config in another way</p>
         */
        public Builder reason(String reason) {
            this.putQueryParameter("Reason", reason);
            this.reason = reason;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder. The ID is an Alibaba Cloud account ID. You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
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
         * <p>The data source. Valid values:</p>
         * <ul>
         * <li><strong>default</strong>: Host baseline.</li>
         * <li><strong>agentless</strong>: Agentless baseline.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>agentless</p>
         */
        public Builder source(String source) {
            this.putQueryParameter("Source", source);
            this.source = source;
            return this;
        }

        /**
         * <p>The operation type. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: Ignore.</li>
         * <li><strong>2</strong>: Cancel ignore.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder type(Integer type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        /**
         * <p>The list of UUIDs of the servers to ignore. You can call the <a href="https://help.aliyun.com/document_detail/141932.html">DescribeCloudCenterInstances</a> operation to obtain the UUIDs of the servers.</p>
         */
        public Builder uuidList(java.util.List<String> uuidList) {
            this.putQueryParameter("UuidList", uuidList);
            this.uuidList = uuidList;
            return this;
        }

        @Override
        public IgnoreCheckItemsRequest build() {
            return new IgnoreCheckItemsRequest(this);
        } 

    } 

    /**
     * 
     * {@link IgnoreCheckItemsRequest} extends {@link TeaModel}
     *
     * <p>IgnoreCheckItemsRequest</p>
     */
    public static class CheckAndRiskTypeList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CheckId")
        private Long checkId;

        @com.aliyun.core.annotation.NameInMap("RiskType")
        private String riskType;

        private CheckAndRiskTypeList(Builder builder) {
            this.checkId = builder.checkId;
            this.riskType = builder.riskType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CheckAndRiskTypeList create() {
            return builder().build();
        }

        /**
         * @return checkId
         */
        public Long getCheckId() {
            return this.checkId;
        }

        /**
         * @return riskType
         */
        public String getRiskType() {
            return this.riskType;
        }

        public static final class Builder {
            private Long checkId; 
            private String riskType; 

            private Builder() {
            } 

            private Builder(CheckAndRiskTypeList model) {
                this.checkId = model.checkId;
                this.riskType = model.riskType;
            } 

            /**
             * <p>The ID of the check item.</p>
             * 
             * <strong>example:</strong>
             * <p>52</p>
             */
            public Builder checkId(Long checkId) {
                this.checkId = checkId;
                return this;
            }

            /**
             * <p>The baseline risk type.</p>
             * 
             * <strong>example:</strong>
             * <p>weak_password</p>
             */
            public Builder riskType(String riskType) {
                this.riskType = riskType;
                return this;
            }

            public CheckAndRiskTypeList build() {
                return new CheckAndRiskTypeList(this);
            } 

        } 

    }
    /**
     * 
     * {@link IgnoreCheckItemsRequest} extends {@link TeaModel}
     *
     * <p>IgnoreCheckItemsRequest</p>
     */
    public static class ContainerItems extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ContainerNames")
        private String containerNames;

        @com.aliyun.core.annotation.NameInMap("Uuid")
        private String uuid;

        private ContainerItems(Builder builder) {
            this.containerNames = builder.containerNames;
            this.uuid = builder.uuid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ContainerItems create() {
            return builder().build();
        }

        /**
         * @return containerNames
         */
        public String getContainerNames() {
            return this.containerNames;
        }

        /**
         * @return uuid
         */
        public String getUuid() {
            return this.uuid;
        }

        public static final class Builder {
            private String containerNames; 
            private String uuid; 

            private Builder() {
            } 

            private Builder(ContainerItems model) {
                this.containerNames = model.containerNames;
                this.uuid = model.uuid;
            } 

            /**
             * <p>The names of the containers to add to the whitelist for the current asset, separated by commas.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;anythingllm,ChuanhuChat&quot;</p>
             */
            public Builder containerNames(String containerNames) {
                this.containerNames = containerNames;
                return this;
            }

            /**
             * <p>The UUID of the asset. You can call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to obtain this parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>14eb2fb6-ab02-4869-a1e1-2cdb0f7*****</p>
             */
            public Builder uuid(String uuid) {
                this.uuid = uuid;
                return this;
            }

            public ContainerItems build() {
                return new ContainerItems(this);
            } 

        } 

    }
}
