package com.aliyun.openservices.lmq.example;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.mqtt.server.ServerConsumer;
import com.alibaba.mqtt.server.callback.StatusListener;
import com.alibaba.mqtt.server.config.ChannelConfig;
import com.alibaba.mqtt.server.config.ConsumerConfig;
import com.alibaba.mqtt.server.model.StatusNotice;
import org.apache.commons.lang3.StringUtils;

/**
 * 使用场景：自定义鉴权 + group降级 + 监听设备上下线事件
 */
public class MQTTClientStatusNoticeProcessForCustomDemo {
    public static void main(String[] args) throws Exception {
        /**
         * 此处参数内容为示意。接入点地址，购买实例，且配置完成后即可获取，接入点地址必须填写分配的域名，不得使用 IP 地址直接连接，否则可能会导致客户端异常。
         */
        String domain = "domain";

        /**
         * 使用的协议和端口必须匹配，为5672。
         */
        int port = 5672;

        /**
         * 此处参数内容为示意。MQTT 实例 ID，购买后控制台获取
         */
        String instanceId = "instanceId";

        /**
         * 此处参数内容为示意。用户名 username，通过添加身份认证获得，https://api.aliyun.com/api/OnsMqtt/2020-04-20/AddCustomAuthIdentity
         * 这里申请的username，secret仅用于监听其他设备上下线事件使用，注意：IdentityType=USER，SignMode=SIGNED
         */
        String username = "username";

        /**
         * 此处参数内容为示意。秘钥 secret，通过添加身份认证获得，https://api.aliyun.com/api/OnsMqtt/2020-04-20/AddCustomAuthIdentity
         * 这里申请的username，secret仅用于监听其他设备上下线事件使用 注意：IdentityType=USER，SignMode=SIGNED
         */
        String secret = "secret";

        /**
         * 此处 mqttGroupId 固定为空字符。
         * */
        String mqttGroupId = StringUtils.EMPTY;

        ChannelConfig channelConfig = new ChannelConfig();
        channelConfig.setDomain(domain);
        channelConfig.setPort(port);
        channelConfig.setInstanceId(instanceId);
        channelConfig.setAccessKey(username);
        channelConfig.setSecretKey(secret);
        channelConfig.setCustomAuth(true);

        ServerConsumer serverConsumer = new ServerConsumer(channelConfig, new ConsumerConfig());
        serverConsumer.start();
        serverConsumer.subscribeStatus(mqttGroupId, new StatusListener() {
            @Override
            public void process(StatusNotice statusNotice) {
                System.out.println(JSONObject.toJSONString(statusNotice));
            }
        });
    }
}
