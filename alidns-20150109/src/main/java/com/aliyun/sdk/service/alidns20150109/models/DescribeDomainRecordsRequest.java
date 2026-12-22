// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link DescribeDomainRecordsRequest} extends {@link RequestModel}
 *
 * <p>DescribeDomainRecordsRequest</p>
 */
public class DescribeDomainRecordsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Direction")
    private String direction;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DomainName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String domainName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GroupId")
    private Long groupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KeyWord")
    private String keyWord;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Line")
    private String line;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderBy")
    private String orderBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Long pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 500, minimum = 1)
    private Long pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RRKeyWord")
    private String RRKeyWord;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SearchMode")
    private String searchMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TypeKeyWord")
    private String typeKeyWord;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ValueKeyWord")
    private String valueKeyWord;

    private DescribeDomainRecordsRequest(Builder builder) {
        super(builder);
        this.direction = builder.direction;
        this.domainName = builder.domainName;
        this.groupId = builder.groupId;
        this.keyWord = builder.keyWord;
        this.lang = builder.lang;
        this.line = builder.line;
        this.orderBy = builder.orderBy;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.RRKeyWord = builder.RRKeyWord;
        this.searchMode = builder.searchMode;
        this.status = builder.status;
        this.type = builder.type;
        this.typeKeyWord = builder.typeKeyWord;
        this.valueKeyWord = builder.valueKeyWord;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDomainRecordsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return direction
     */
    public String getDirection() {
        return this.direction;
    }

    /**
     * @return domainName
     */
    public String getDomainName() {
        return this.domainName;
    }

    /**
     * @return groupId
     */
    public Long getGroupId() {
        return this.groupId;
    }

    /**
     * @return keyWord
     */
    public String getKeyWord() {
        return this.keyWord;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return line
     */
    public String getLine() {
        return this.line;
    }

    /**
     * @return orderBy
     */
    public String getOrderBy() {
        return this.orderBy;
    }

    /**
     * @return pageNumber
     */
    public Long getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Long getPageSize() {
        return this.pageSize;
    }

    /**
     * @return RRKeyWord
     */
    public String getRRKeyWord() {
        return this.RRKeyWord;
    }

    /**
     * @return searchMode
     */
    public String getSearchMode() {
        return this.searchMode;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return typeKeyWord
     */
    public String getTypeKeyWord() {
        return this.typeKeyWord;
    }

    /**
     * @return valueKeyWord
     */
    public String getValueKeyWord() {
        return this.valueKeyWord;
    }

    public static final class Builder extends Request.Builder<DescribeDomainRecordsRequest, Builder> {
        private String direction; 
        private String domainName; 
        private Long groupId; 
        private String keyWord; 
        private String lang; 
        private String line; 
        private String orderBy; 
        private Long pageNumber; 
        private Long pageSize; 
        private String RRKeyWord; 
        private String searchMode; 
        private String status; 
        private String type; 
        private String typeKeyWord; 
        private String valueKeyWord; 

        private Builder() {
            super();
        } 

        private Builder(DescribeDomainRecordsRequest request) {
            super(request);
            this.direction = request.direction;
            this.domainName = request.domainName;
            this.groupId = request.groupId;
            this.keyWord = request.keyWord;
            this.lang = request.lang;
            this.line = request.line;
            this.orderBy = request.orderBy;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.RRKeyWord = request.RRKeyWord;
            this.searchMode = request.searchMode;
            this.status = request.status;
            this.type = request.type;
            this.typeKeyWord = request.typeKeyWord;
            this.valueKeyWord = request.valueKeyWord;
        } 

        /**
         * <p>The sorting direction. Valid values: DESC, ASC. Default value: DESC.</p>
         * 
         * <strong>example:</strong>
         * <p>DESC</p>
         */
        public Builder direction(String direction) {
            this.putQueryParameter("Direction", direction);
            this.direction = direction;
            return this;
        }

        /**
         * <p>The domain name.&lt;props=&quot;china&quot;&gt; For more information, see <a href="https://help.aliyun.com/zh/dns/api-alidns-2015-01-09-describedomains?spm=a2c4g.11186623.help-menu-search-29697.d_0">DescribeDomains</a>.
         * &lt;props=&quot;intl&quot;&gt;For more information, see <a href="https://www.alibabacloud.com/help/zh/dns/api-alidns-2015-01-09-describedomains?spm=a2c63.p38356.help-menu-search-29697.d_0">DescribeDomains</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        public Builder domainName(String domainName) {
            this.putQueryParameter("DomainName", domainName);
            this.domainName = domainName;
            return this;
        }

        /**
         * <p>The ID of the domain group.</p>
         * <ul>
         * <li><p>If you do not specify GroupId, the query is performed on all domain names.</p>
         * </li>
         * <li><p>If you set GroupId to 0, an empty result is returned.</p>
         * </li>
         * <li><p>If you set GroupId to -1, the query is performed on the default group. The default group includes domain names that are not assigned to a group.</p>
         * </li>
         * <li><p>If you set GroupId to -2, the query is performed on all domain names.</p>
         * </li>
         * <li><p>If you specify another value for GroupId, the query is performed on the specified group.
         * &lt;props=&quot;china&quot;&gt;For more information, see <a href="https://help.aliyun.com/zh/dns/api-alidns-2015-01-09-describedomaingroups?spm=a2c4g.11186623.help-menu-search-29697.d_0">DescribeDomainGroups</a>.
         * &lt;props=&quot;intl&quot;&gt;For more information, see <a href="https://www.alibabacloud.com/help/zh/dns/api-alidns-2015-01-09-describedomaingroups?spm=a2c63.p38356.help-menu-search-29697.d_0">DescribeDomainGroups</a>.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2****</p>
         */
        public Builder groupId(Long groupId) {
            this.putQueryParameter("GroupId", groupId);
            this.groupId = groupId;
            return this;
        }

        /**
         * <p>The keyword.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder keyWord(String keyWord) {
            this.putQueryParameter("KeyWord", keyWord);
            this.keyWord = keyWord;
            return this;
        }

        /**
         * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><p><strong>zh</strong>: Chinese</p>
         * </li>
         * <li><p><strong>en</strong>: English</p>
         * </li>
         * </ul>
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
         * <p>The DNS resolution line. Default value: <strong>default</strong>.</p>
         * <p>For more information, see:
         * &lt;props=&quot;china&quot;&gt;<a href="https://help.aliyun.com/document_detail/29807.html">Enumeration of DNS resolution lines</a>.</p>
         * <p>&lt;props=&quot;intl&quot;&gt;</p>
         * <p><a href="https://www.alibabacloud.com/help/zh/doc-detail/29807.htm">Enumeration of DNS resolution lines</a></p>
         * 
         * <strong>example:</strong>
         * <p>cn_mobile_anhui</p>
         */
        public Builder line(String line) {
            this.putQueryParameter("Line", line);
            this.line = line;
            return this;
        }

        /**
         * <p>The sorting method. Records are sorted in descending order based on the time they were added.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        public Builder orderBy(String orderBy) {
            this.putQueryParameter("OrderBy", orderBy);
            this.orderBy = orderBy;
            return this;
        }

        /**
         * <p>The page number. The value starts from <strong>1</strong>. Default value: <strong>1</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Long pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries to return on each page for a paged query. Maximum value: <strong>500</strong>. Default value: <strong>20</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Long pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The keyword for the host record. The search uses a fuzzy match pattern and is not case-sensitive.</p>
         * 
         * <strong>example:</strong>
         * <p>www</p>
         */
        public Builder RRKeyWord(String RRKeyWord) {
            this.putQueryParameter("RRKeyWord", RRKeyWord);
            this.RRKeyWord = RRKeyWord;
            return this;
        }

        /**
         * <p>The search mode. Valid values: LIKE, EXACT, ADVANCED, and <strong>COMBINATION</strong>.</p>
         * <ul>
         * <li><p>If you set this parameter to LIKE or EXACT, use the KeyWord parameter. The RRKeyWord, TypeKeyWord, ValueKeyWord, Type, Line, and Status parameters are invalid.</p>
         * </li>
         * <li><p>If you set this parameter to ADVANCED, use the RRKeyWord, TypeKeyWord, ValueKeyWord, Type, Line, and Status parameters. The RRKeyWord and ValueKeyWord parameters support fuzzy matching.</p>
         * </li>
         * <li><p>If you set this parameter to COMBINATION, use the RRKeyWord, TypeKeyWord, ValueKeyWord, Type, Line, and Status parameters. All these parameters support only exact matching.</p>
         * </li>
         * <li><p>If you do not specify this parameter:</p>
         * <ul>
         * <li><p>If you specify the keyWord parameter, the search mode is set to LIKE.</p>
         * </li>
         * <li><p>If you do not specify the keyWord parameter, RRKeyWord and ValueKeyWord support fuzzy matching, and TypeKeyWord, Type, Line, and Status support exact matching.</p>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>LIKE</p>
         */
        public Builder searchMode(String searchMode) {
            this.putQueryParameter("SearchMode", searchMode);
            this.searchMode = searchMode;
            return this;
        }

        /**
         * <p>The status of the DNS record. Valid values:</p>
         * <p>Enable: The DNS record is enabled.</p>
         * <p>Disable: The DNS record is paused.</p>
         * 
         * <strong>example:</strong>
         * <p>Enable</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The type of the DNS record. For more information, see:</p>
         * <p>&lt;props=&quot;china&quot;&gt;<a href="https://help.aliyun.com/document_detail/29805.html">DNS record types</a>
         * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/doc-detail/29805.htm">DNS record types</a></p>
         * 
         * <strong>example:</strong>
         * <p>A</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        /**
         * <p>The keyword for the record type. The search uses an exact match and is not case-sensitive.</p>
         * 
         * <strong>example:</strong>
         * <p>MX</p>
         */
        public Builder typeKeyWord(String typeKeyWord) {
            this.putQueryParameter("TypeKeyWord", typeKeyWord);
            this.typeKeyWord = typeKeyWord;
            return this;
        }

        /**
         * <p>The keyword for the record value. The search uses a fuzzy match pattern and is not case-sensitive.</p>
         * 
         * <strong>example:</strong>
         * <p>com</p>
         */
        public Builder valueKeyWord(String valueKeyWord) {
            this.putQueryParameter("ValueKeyWord", valueKeyWord);
            this.valueKeyWord = valueKeyWord;
            return this;
        }

        @Override
        public DescribeDomainRecordsRequest build() {
            return new DescribeDomainRecordsRequest(this);
        } 

    } 

}
