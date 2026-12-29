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
 * {@link ModifyDeleteVulWhitelistRequest} extends {@link RequestModel}
 *
 * <p>ModifyDeleteVulWhitelistRequest</p>
 */
public class ModifyDeleteVulWhitelistRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Whitelist")
    private String whitelist;

    private ModifyDeleteVulWhitelistRequest(Builder builder) {
        super(builder);
        this.whitelist = builder.whitelist;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyDeleteVulWhitelistRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return whitelist
     */
    public String getWhitelist() {
        return this.whitelist;
    }

    public static final class Builder extends Request.Builder<ModifyDeleteVulWhitelistRequest, Builder> {
        private String whitelist; 

        private Builder() {
            super();
        } 

        private Builder(ModifyDeleteVulWhitelistRequest request) {
            super(request);
            this.whitelist = request.whitelist;
        } 

        /**
         * <p>The vulnerability whitelist entries to remove. The value of this parameter is in JSON format.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;[{&quot;Type&quot;:&quot;sys&quot;,&quot;TargetInfo&quot;:&quot;{&quot;type&quot;:&quot;GroupId&quot;,&quot;uuids&quot;:[],&quot;groupIds&quot;:[9273980]}&quot;,&quot;AliasName&quot;:&quot;2021-09 Servicing Stack Update for Windows Server 2016 for x64-based Systems (KB5005698)&quot;,&quot;Id&quot;:2351979,&quot;Reason&quot;:&quot;c&quot;,&quot;Name&quot;:&quot;5005698&quot;,&quot;id&quot;:2}]&quot;</p>
         */
        public Builder whitelist(String whitelist) {
            this.putQueryParameter("Whitelist", whitelist);
            this.whitelist = whitelist;
            return this;
        }

        @Override
        public ModifyDeleteVulWhitelistRequest build() {
            return new ModifyDeleteVulWhitelistRequest(this);
        } 

    } 

}
