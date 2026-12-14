// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.domain20180129.models;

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
 * {@link UpdateDomainToDomainGroupRequest} extends {@link RequestModel}
 *
 * <p>UpdateDomainToDomainGroupRequest</p>
 */
public class UpdateDomainToDomainGroupRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DataSource")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer dataSource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DomainGroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long domainGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DomainName")
    private java.util.List<String> domainName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("FileToUpload")
    private String fileToUpload;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Replace")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean replace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserClientIp")
    private String userClientIp;

    private UpdateDomainToDomainGroupRequest(Builder builder) {
        super(builder);
        this.dataSource = builder.dataSource;
        this.domainGroupId = builder.domainGroupId;
        this.domainName = builder.domainName;
        this.fileToUpload = builder.fileToUpload;
        this.lang = builder.lang;
        this.replace = builder.replace;
        this.userClientIp = builder.userClientIp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateDomainToDomainGroupRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dataSource
     */
    public Integer getDataSource() {
        return this.dataSource;
    }

    /**
     * @return domainGroupId
     */
    public Long getDomainGroupId() {
        return this.domainGroupId;
    }

    /**
     * @return domainName
     */
    public java.util.List<String> getDomainName() {
        return this.domainName;
    }

    /**
     * @return fileToUpload
     */
    public String getFileToUpload() {
        return this.fileToUpload;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return replace
     */
    public Boolean getReplace() {
        return this.replace;
    }

    /**
     * @return userClientIp
     */
    public String getUserClientIp() {
        return this.userClientIp;
    }

    public static final class Builder extends Request.Builder<UpdateDomainToDomainGroupRequest, Builder> {
        private Integer dataSource; 
        private Long domainGroupId; 
        private java.util.List<String> domainName; 
        private String fileToUpload; 
        private String lang; 
        private Boolean replace; 
        private String userClientIp; 

        private Builder() {
            super();
        } 

        private Builder(UpdateDomainToDomainGroupRequest request) {
            super(request);
            this.dataSource = request.dataSource;
            this.domainGroupId = request.domainGroupId;
            this.domainName = request.domainName;
            this.fileToUpload = request.fileToUpload;
            this.lang = request.lang;
            this.replace = request.replace;
            this.userClientIp = request.userClientIp;
        } 

        /**
         * <p>The source of the domain names. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: Custom input.</li>
         * <li><strong>2</strong>: File upload.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder dataSource(Integer dataSource) {
            this.putQueryParameter("DataSource", dataSource);
            this.dataSource = dataSource;
            return this;
        }

        /**
         * <p>The ID of the domain name group. You can call the <a href="https://help.aliyun.com/document_detail/69362.html">QueryDomainGroupList</a> operation to query the ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1234</p>
         */
        public Builder domainGroupId(Long domainGroupId) {
            this.putQueryParameter("DomainGroupId", domainGroupId);
            this.domainGroupId = domainGroupId;
            return this;
        }

        /**
         * <p>The custom domain names. This parameter is required when the domain name source is custom input.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        public Builder domainName(java.util.List<String> domainName) {
            this.putQueryParameter("DomainName", domainName);
            this.domainName = domainName;
            return this;
        }

        /**
         * <p>The <strong>xls</strong> or <strong>xlsx</strong> file with Base64 encoding. This parameter is required when the domain name source is a file. The file must contain one domain name per line. The maximum size of a single uploaded file is <strong>2 MB</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>dGVzdA==</p>
         */
        public Builder fileToUpload(String fileToUpload) {
            this.putBodyParameter("FileToUpload", fileToUpload);
            this.fileToUpload = fileToUpload;
            return this;
        }

        /**
         * <p>The language of the error message returned by the API operation. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
         * </ul>
         * <p>Default value: <strong>en</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>en</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>Specifies whether to replace the domain names in the current group. Valid values:</p>
         * <ul>
         * <li><strong>false</strong>: Adds domain names to the group.</li>
         * <li><strong>true</strong>: Replaces the existing domain names in the group.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder replace(Boolean replace) {
            this.putQueryParameter("Replace", replace);
            this.replace = replace;
            return this;
        }

        /**
         * <p>The IP address of the user. You can set this parameter to <strong>127.0.0.1</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>127.0.0.1</p>
         */
        public Builder userClientIp(String userClientIp) {
            this.putQueryParameter("UserClientIp", userClientIp);
            this.userClientIp = userClientIp;
            return this;
        }

        @Override
        public UpdateDomainToDomainGroupRequest build() {
            return new UpdateDomainToDomainGroupRequest(this);
        } 

    } 

}
