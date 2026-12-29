// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloudfw20171207.models;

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
 * {@link ListTlsInspectRulesRequest} extends {@link RequestModel}
 *
 * <p>ListTlsInspectRulesRequest</p>
 */
public class ListTlsInspectRulesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AssociationStatus")
    private String associationStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InspectMode")
    private String inspectMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Source")
    private String source;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TlsInspectRuleDescription")
    private String tlsInspectRuleDescription;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TlsInspectRuleId")
    private String tlsInspectRuleId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TlsInspectRuleName")
    private String tlsInspectRuleName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TlsInspectRuleStatus")
    private String tlsInspectRuleStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TlsInspectScopeId")
    private String tlsInspectScopeId;

    private ListTlsInspectRulesRequest(Builder builder) {
        super(builder);
        this.associationStatus = builder.associationStatus;
        this.currentPage = builder.currentPage;
        this.inspectMode = builder.inspectMode;
        this.pageSize = builder.pageSize;
        this.source = builder.source;
        this.tlsInspectRuleDescription = builder.tlsInspectRuleDescription;
        this.tlsInspectRuleId = builder.tlsInspectRuleId;
        this.tlsInspectRuleName = builder.tlsInspectRuleName;
        this.tlsInspectRuleStatus = builder.tlsInspectRuleStatus;
        this.tlsInspectScopeId = builder.tlsInspectScopeId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListTlsInspectRulesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return associationStatus
     */
    public String getAssociationStatus() {
        return this.associationStatus;
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return inspectMode
     */
    public String getInspectMode() {
        return this.inspectMode;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    /**
     * @return tlsInspectRuleDescription
     */
    public String getTlsInspectRuleDescription() {
        return this.tlsInspectRuleDescription;
    }

    /**
     * @return tlsInspectRuleId
     */
    public String getTlsInspectRuleId() {
        return this.tlsInspectRuleId;
    }

    /**
     * @return tlsInspectRuleName
     */
    public String getTlsInspectRuleName() {
        return this.tlsInspectRuleName;
    }

    /**
     * @return tlsInspectRuleStatus
     */
    public String getTlsInspectRuleStatus() {
        return this.tlsInspectRuleStatus;
    }

    /**
     * @return tlsInspectScopeId
     */
    public String getTlsInspectScopeId() {
        return this.tlsInspectScopeId;
    }

    public static final class Builder extends Request.Builder<ListTlsInspectRulesRequest, Builder> {
        private String associationStatus; 
        private Integer currentPage; 
        private String inspectMode; 
        private Integer pageSize; 
        private String source; 
        private String tlsInspectRuleDescription; 
        private String tlsInspectRuleId; 
        private String tlsInspectRuleName; 
        private String tlsInspectRuleStatus; 
        private String tlsInspectScopeId; 

        private Builder() {
            super();
        } 

        private Builder(ListTlsInspectRulesRequest request) {
            super(request);
            this.associationStatus = request.associationStatus;
            this.currentPage = request.currentPage;
            this.inspectMode = request.inspectMode;
            this.pageSize = request.pageSize;
            this.source = request.source;
            this.tlsInspectRuleDescription = request.tlsInspectRuleDescription;
            this.tlsInspectRuleId = request.tlsInspectRuleId;
            this.tlsInspectRuleName = request.tlsInspectRuleName;
            this.tlsInspectRuleStatus = request.tlsInspectRuleStatus;
            this.tlsInspectScopeId = request.tlsInspectScopeId;
        } 

        /**
         * <p>The association status of the firewall for the TLS inspection policy. Valid values:</p>
         * <ul>
         * <li><strong>associated</strong>: Associated.</li>
         * <li><strong>unassociated</strong>: Unassociated.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>associated</p>
         */
        public Builder associationStatus(String associationStatus) {
            this.putQueryParameter("AssociationStatus", associationStatus);
            this.associationStatus = associationStatus;
            return this;
        }

        /**
         * <p>The page number for the paging query. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.putQueryParameter("CurrentPage", currentPage);
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The TLS inspection mode. Valid values:</p>
         * <ul>
         * <li><strong>offload</strong>: TLS offload decryption inspection (default).</li>
         * <li><strong>certOnly</strong>: Certificate inspection only. Service traffic is not decrypted.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>offload</p>
         */
        public Builder inspectMode(String inspectMode) {
            this.putQueryParameter("InspectMode", inspectMode);
            this.inspectMode = inspectMode;
            return this;
        }

        /**
         * <p>The settings for the number of entries to return per page in a paging query.</p>
         * <p>Default value: 20, which indicates 20 entries per page. Maximum value: 50.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The source address for TLS inspection.</p>
         * 
         * <strong>example:</strong>
         * <p>1.2.3.*</p>
         */
        public Builder source(String source) {
            this.putQueryParameter("Source", source);
            this.source = source;
            return this;
        }

        /**
         * <p>The description of the TLS inspection policy. The description can be up to 256 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Description1</p>
         */
        public Builder tlsInspectRuleDescription(String tlsInspectRuleDescription) {
            this.putQueryParameter("TlsInspectRuleDescription", tlsInspectRuleDescription);
            this.tlsInspectRuleDescription = tlsInspectRuleDescription;
            return this;
        }

        /**
         * <p>The ID of the TLS inspection policy.</p>
         * 
         * <strong>example:</strong>
         * <p>tir-ed0db721f*****ab262</p>
         */
        public Builder tlsInspectRuleId(String tlsInspectRuleId) {
            this.putQueryParameter("TlsInspectRuleId", tlsInspectRuleId);
            this.tlsInspectRuleId = tlsInspectRuleId;
            return this;
        }

        /**
         * <p>Policy Name of the TLS inspection policy. Policy Name can be up to 256 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Name1</p>
         */
        public Builder tlsInspectRuleName(String tlsInspectRuleName) {
            this.putQueryParameter("TlsInspectRuleName", tlsInspectRuleName);
            this.tlsInspectRuleName = tlsInspectRuleName;
            return this;
        }

        /**
         * <p>The status of the TLS inspection policy. Valid values:</p>
         * <ul>
         * <li><strong>enabled</strong>: Enabled.</li>
         * <li><strong>disabled</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enabled</p>
         */
        public Builder tlsInspectRuleStatus(String tlsInspectRuleStatus) {
            this.putQueryParameter("TlsInspectRuleStatus", tlsInspectRuleStatus);
            this.tlsInspectRuleStatus = tlsInspectRuleStatus;
            return this;
        }

        /**
         * <p>The ID of the TLS inspection scope.</p>
         * 
         * <strong>example:</strong>
         * <p>tis-861a86c******82d4</p>
         */
        public Builder tlsInspectScopeId(String tlsInspectScopeId) {
            this.putQueryParameter("TlsInspectScopeId", tlsInspectScopeId);
            this.tlsInspectScopeId = tlsInspectScopeId;
            return this;
        }

        @Override
        public ListTlsInspectRulesRequest build() {
            return new ListTlsInspectRulesRequest(this);
        } 

    } 

}
