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
 * {@link CheckTrialFixCountRequest} extends {@link RequestModel}
 *
 * <p>CheckTrialFixCountRequest</p>
 */
public class CheckTrialFixCountRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Info")
    private String info;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    @com.aliyun.core.annotation.Validation(required = true)
    private String type;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Uuids")
    private java.util.List<String> uuids;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VulNames")
    private java.util.List<String> vulNames;

    private CheckTrialFixCountRequest(Builder builder) {
        super(builder);
        this.info = builder.info;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.type = builder.type;
        this.uuids = builder.uuids;
        this.vulNames = builder.vulNames;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CheckTrialFixCountRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return info
     */
    public String getInfo() {
        return this.info;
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
     * @return uuids
     */
    public java.util.List<String> getUuids() {
        return this.uuids;
    }

    /**
     * @return vulNames
     */
    public java.util.List<String> getVulNames() {
        return this.vulNames;
    }

    public static final class Builder extends Request.Builder<CheckTrialFixCountRequest, Builder> {
        private String info; 
        private Long resourceDirectoryAccountId; 
        private String type; 
        private java.util.List<String> uuids; 
        private java.util.List<String> vulNames; 

        private Builder() {
            super();
        } 

        private Builder(CheckTrialFixCountRequest request) {
            super(request);
            this.info = request.info;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.type = request.type;
            this.uuids = request.uuids;
            this.vulNames = request.vulNames;
        } 

        /**
         * <p>The information about the vulnerability to be handled. This parameter is in JSON format and includes the following fields:</p>
         * <ul>
         * <li><strong>name</strong>: The name of the vulnerability.</li>
         * <li><strong>uuid</strong>: The UUID of the server where the vulnerability exists.</li>
         * <li><strong>tag</strong>: The tag of the vulnerability. Valid values:<ul>
         * <li><strong>oval</strong>: Linux software vulnerability</li>
         * <li><strong>system</strong>: Windows system vulnerability</li>
         * <li><strong>cms</strong>: Web-CMS vulnerability</li>
         * </ul>
         * </li>
         * </ul>
         * <blockquote>
         * <p>Pass this parameter by using Info or by using a combination of VulNames and Uuids.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;name&quot;:&quot;oval:com.redhat.rhsa:def:20192143&quot;,&quot;uuid&quot;:&quot;80ee3226-1f96-4da0-a3ed-55c104e2****&quot;,&quot;tag&quot;:&quot;oval&quot;}]</p>
         */
        public Builder info(String info) {
            this.putQueryParameter("Info", info);
            this.info = info;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder. The ID is an Alibaba Cloud account ID.</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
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
         * <p>The type of the vulnerability to be fixed. Valid values:</p>
         * <ul>
         * <li><strong>cve</strong>: Linux vulnerability</li>
         * <li><strong>sys</strong>: Windows vulnerability</li>
         * <li><strong>cms</strong>: Web-CMS vulnerability</li>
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
         * <p>The list of server UUIDs.</p>
         */
        public Builder uuids(java.util.List<String> uuids) {
            this.putQueryParameter("Uuids", uuids);
            this.uuids = uuids;
            return this;
        }

        /**
         * <p>The collection of vulnerability names.</p>
         */
        public Builder vulNames(java.util.List<String> vulNames) {
            this.putQueryParameter("VulNames", vulNames);
            this.vulNames = vulNames;
            return this;
        }

        @Override
        public CheckTrialFixCountRequest build() {
            return new CheckTrialFixCountRequest(this);
        } 

    } 

}
